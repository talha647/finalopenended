package com.example.myapplication.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.ChatMessageEntity;
import com.example.myapplication.network.GeminiApiService;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class AiAssistantFragment extends Fragment {

    private RecyclerView recyclerChat;
    private TextInputEditText etChatInput;
    private MaterialButton btnSendChat, chipCareer, chipCv, chipInterview, chipSaving;
    private ProgressBar progressAi;
    private ChatAdapter chatAdapter;
    private final List<ChatMessageEntity> messageList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ai_assistant, container, false);

        recyclerChat = view.findViewById(R.id.recycler_chat);
        etChatInput = view.findViewById(R.id.et_chat_input);
        btnSendChat = view.findViewById(R.id.btn_send_chat);
        progressAi = view.findViewById(R.id.progress_ai);

        chipCareer = view.findViewById(R.id.chip_career);
        chipCv = view.findViewById(R.id.chip_cv);
        chipInterview = view.findViewById(R.id.chip_interview);
        chipSaving = view.findViewById(R.id.chip_saving);

        LinearLayoutManager layoutManager = new LinearLayoutManager(requireContext());
        layoutManager.setStackFromEnd(true);
        recyclerChat.setLayoutManager(layoutManager);

        chatAdapter = new ChatAdapter(messageList);
        recyclerChat.setAdapter(chatAdapter);

        loadChatHistory();

        // Check if opened with an auto-prompt from career detail
        if (getArguments() != null && getArguments().containsKey("AUTO_PROMPT")) {
            String autoPrompt = getArguments().getString("AUTO_PROMPT");
            getArguments().remove("AUTO_PROMPT");
            if (autoPrompt != null && !autoPrompt.isEmpty()) {
                sendPromptToAi(autoPrompt);
            }
        }

        btnSendChat.setOnClickListener(v -> {
            String prompt = etChatInput.getText() != null ? etChatInput.getText().toString().trim() : "";
            if (!prompt.isEmpty()) {
                etChatInput.setText("");
                sendPromptToAi(prompt);
            }
        });

        chipCareer.setOnClickListener(v -> sendPromptToAi("Which career is best for me as a computer science student?"));
        chipCv.setOnClickListener(v -> sendPromptToAi("How can I improve my CV and make it ATS-friendly?"));
        chipInterview.setOnClickListener(v -> sendPromptToAi("Prepare me for a Java and Android software engineer interview."));
        chipSaving.setOnClickListener(v -> sendPromptToAi("Give me a smart monthly saving plan to save Rs. 100,000 this year."));

        return view;
    }

    private void loadChatHistory() {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            List<ChatMessageEntity> history = db.chatDao().getAllMessages();
            messageList.clear();
            if (history != null && !history.isEmpty()) {
                messageList.addAll(history);
            } else {
                // Add initial greeting
                ChatMessageEntity greeting = new ChatMessageEntity("ai", "Hello! I am your AI Career & Job Assistant. How can I help you today?", System.currentTimeMillis());
                db.chatDao().insertMessage(greeting);
                messageList.add(greeting);
            }
            chatAdapter.notifyDataSetChanged();
            if (!messageList.isEmpty()) {
                recyclerChat.scrollToPosition(messageList.size() - 1);
            }
        } catch (Exception ignored) {}
    }

    private void sendPromptToAi(String prompt) {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            ChatMessageEntity userMsg = new ChatMessageEntity("user", prompt, System.currentTimeMillis());
            db.chatDao().insertMessage(userMsg);
            messageList.add(userMsg);
            chatAdapter.notifyItemInserted(messageList.size() - 1);
            recyclerChat.scrollToPosition(messageList.size() - 1);

            progressAi.setVisibility(View.VISIBLE);
            btnSendChat.setEnabled(false);

            GeminiApiService.generateAiResponse(messageList, new GeminiApiService.AiCallback() {
                @Override
                public void onSuccess(String response) {
                    if (!isAdded()) return;
                    progressAi.setVisibility(View.GONE);
                    btnSendChat.setEnabled(true);

                    ChatMessageEntity aiMsg = new ChatMessageEntity("ai", response, System.currentTimeMillis());
                    try {
                        db.chatDao().insertMessage(aiMsg);
                    } catch (Exception ignored) {}
                    messageList.add(aiMsg);
                    chatAdapter.notifyItemInserted(messageList.size() - 1);
                    recyclerChat.scrollToPosition(messageList.size() - 1);
                }

                @Override
                public void onError(String error) {
                    if (!isAdded()) return;
                    progressAi.setVisibility(View.GONE);
                    btnSendChat.setEnabled(true);

                    ChatMessageEntity errorMsg = new ChatMessageEntity("ai", error, System.currentTimeMillis());
                    messageList.add(errorMsg);
                    chatAdapter.notifyItemInserted(messageList.size() - 1);
                    recyclerChat.scrollToPosition(messageList.size() - 1);
                }
            });
        } catch (Exception e) {
            progressAi.setVisibility(View.GONE);
            btnSendChat.setEnabled(true);
            Toast.makeText(requireContext(), "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    // Chat Adapter
    public static class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ChatViewHolder> {
        private final List<ChatMessageEntity> messages;

        public ChatAdapter(List<ChatMessageEntity> messages) {
            this.messages = messages;
        }

        @NonNull
        @Override
        public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_chat_message, parent, false);
            return new ChatViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ChatViewHolder holder, int position) {
            ChatMessageEntity msg = messages.get(position);
            boolean isUser = "user".equals(msg.getSender());
            holder.tvSender.setText(isUser ? "You (Job Seeker)" : "AI Career & Job Assistant");
            holder.tvMessage.setText(msg.getMessage());
        }

        @Override
        public int getItemCount() {
            return messages.size();
        }

        static class ChatViewHolder extends RecyclerView.ViewHolder {
            TextView tvSender, tvMessage;
            public ChatViewHolder(@NonNull View itemView) {
                super(itemView);
                tvSender = itemView.findViewById(R.id.tv_chat_sender);
                tvMessage = itemView.findViewById(R.id.tv_chat_message);
            }
        }
    }
}
