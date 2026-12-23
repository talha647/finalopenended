package com.example.myapplication.network;

import android.os.Handler;
import android.os.Looper;

import com.example.myapplication.data.database.ChatMessageEntity;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class GeminiApiService {
    private static final String TAG = "GeminiApiService";

    // =====================================================================================
    // MANUALLY ENTER YOUR GEMINI API KEY HERE (ENCLOSED IN DOUBLE QUOTES "")
    // =====================================================================================
    private static final String MANUAL_API_KEY = "AQ.Ab8RN6Jxg_35RIC_tFs30fjXcpzFR0Y9DXjkSg5MmCnXjPn7oA";

    private static final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build();

    private static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");

    public interface AiCallback {
        void onSuccess(String response);
        void onError(String error);
    }

    public static void generateAiResponse(String prompt, AiCallback callback) {
        List<ChatMessageEntity> list = new ArrayList<>();
        list.add(new ChatMessageEntity("user", prompt, System.currentTimeMillis()));
        generateAiResponse(list, callback);
    }

    public static void generateAiResponse(List<ChatMessageEntity> conversationHistory, AiCallback callback) {
        if (MANUAL_API_KEY == null || MANUAL_API_KEY.trim().isEmpty() || MANUAL_API_KEY.equals("YOUR_GEMINI_API_KEY_HERE")) {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(() -> callback.onError(
                    "Gemini API key is not configured.\n\nPlease open 'GeminiApiService.java' and ensure your API key is entered correctly."
            ));
            return;
        }

        // Try gemini-1.5-flash first
        String primaryUrl = "https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key=" + MANUAL_API_KEY;
        sendGeminiRequest(primaryUrl, conversationHistory, callback, true);
    }

    private static void sendGeminiRequest(String url, List<ChatMessageEntity> conversationHistory, AiCallback callback, boolean allowFallback) {
        try {
            JSONObject jsonBody = new JSONObject();
            JSONArray contentsArray = new JSONArray();

            JSONObject sysObj = new JSONObject();
            sysObj.put("role", "user");
            JSONArray sysParts = new JSONArray();
            JSONObject sysPart = new JSONObject();
            sysPart.put("text", "System Instructions: You are a helpful general-purpose AI assistant and career guidance expert. Answer accurately in English, Urdu, or Roman Urdu as requested.");
            sysParts.put(sysPart);
            sysObj.put("parts", sysParts);
            contentsArray.put(sysObj);

            JSONObject modelAck = new JSONObject();
            modelAck.put("role", "model");
            JSONArray ackParts = new JSONArray();
            JSONObject ackPart = new JSONObject();
            ackPart.put("text", "Understood. I am ready to assist.");
            ackParts.put(ackPart);
            modelAck.put("parts", ackParts);
            contentsArray.put(modelAck);

            if (conversationHistory != null) {
                for (ChatMessageEntity msg : conversationHistory) {
                    JSONObject contentObj = new JSONObject();
                    String role = "user".equals(msg.getSender()) ? "user" : "model";
                    contentObj.put("role", role);

                    JSONArray partsArray = new JSONArray();
                    JSONObject partObj = new JSONObject();
                    partObj.put("text", msg.getMessage() != null ? msg.getMessage() : "");
                    partsArray.put(partObj);
                    contentObj.put("parts", partsArray);

                    contentsArray.put(contentObj);
                }
            }
            jsonBody.put("contents", contentsArray);

            RequestBody body = RequestBody.create(jsonBody.toString(), JSON);
            Request request = new Request.Builder()
                    .url(url)
                    .post(body)
                    .build();

            client.newCall(request).enqueue(new Callback() {
                @Override
                public void onFailure(Call call, IOException e) {
                    Handler handler = new Handler(Looper.getMainLooper());
                    String errorMsg = "Network error: " + (e.getMessage() != null ? e.getMessage() : "Check internet connection");
                    handler.post(() -> callback.onError(errorMsg));
                }

                @Override
                public void onResponse(Call call, Response response) throws IOException {
                    Handler handler = new Handler(Looper.getMainLooper());
                    if (response.isSuccessful() && response.body() != null) {
                        try {
                            String responseBody = response.body().string();
                            JSONObject jsonResponse = new JSONObject(responseBody);
                            JSONArray candidates = jsonResponse.getJSONArray("candidates");
                            if (candidates.length() > 0) {
                                JSONObject candidate = candidates.getJSONObject(0);
                                JSONObject content = candidate.getJSONObject("content");
                                JSONArray parts = content.getJSONArray("parts");
                                if (parts.length() > 0) {
                                    String text = parts.getJSONObject(0).getString("text");
                                    handler.post(() -> callback.onSuccess(text));
                                    return;
                                }
                            }
                            handler.post(() -> callback.onError("Received empty response from Gemini."));
                        } catch (Exception e) {
                            handler.post(() -> callback.onError("Parsing error: " + e.getMessage()));
                        }
                    } else {
                        int code = response.code();
                        if (code == 404 && allowFallback) {
                            // Self-healing fallback: if gemini-1.5-flash returns 404, automatically retry with gemini-pro
                            String fallbackUrl = "https://generativelanguage.googleapis.com/v1/models/gemini-pro:generateContent?key=" + MANUAL_API_KEY;
                            sendGeminiRequest(fallbackUrl, conversationHistory, callback, false);
                            return;
                        }

                        String errorMsg;
                        if (code == 400 || code == 403) {
                            errorMsg = "Invalid API key or unauthorized request (400/403). Please verify your Gemini API key.";
                        } else if (code == 404) {
                            errorMsg = "API endpoint not found (404). Please verify your API key and model access in Google AI Studio.";
                        } else if (code == 429) {
                            errorMsg = "API rate limit exceeded (429). Please wait a moment and try again.";
                        } else if (code >= 500) {
                            errorMsg = "Gemini server error (Code " + code + "). Please try again later.";
                        } else {
                            errorMsg = "API error (Code " + code + "). Please verify your request.";
                        }
                        handler.post(() -> callback.onError(errorMsg));
                    }
                }
            });
        } catch (Exception e) {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.post(() -> callback.onError("Request creation error: " + e.getMessage()));
        }
    }
}
