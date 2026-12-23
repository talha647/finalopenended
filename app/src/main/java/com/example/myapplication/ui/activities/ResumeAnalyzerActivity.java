package com.example.myapplication.ui.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.network.GeminiApiService;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ResumeAnalyzerActivity extends AppCompatActivity {

    private TextInputEditText etResumeText;
    private MaterialButton btnAnalyze;
    private TextView tvReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resume_analyzer);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("AI Resume Analyzer Activity");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etResumeText = findViewById(R.id.et_resume_text);
        btnAnalyze = findViewById(R.id.btn_analyze_resume);
        tvReport = findViewById(R.id.tv_resume_report);

        btnAnalyze.setOnClickListener(v -> {
            String resume = etResumeText.getText() != null ? etResumeText.getText().toString().trim() : "";
            if (resume.isEmpty()) {
                resume = "Computer science student with experience in Java, Android development, XML layouts, and Room database.";
            }

            String prompt = "Analyze this resume text and give an ATS score out of 100, 3 strengths, 3 weaknesses, and key improvement tips:\n\n" + resume;
            tvReport.setText("Gemini AI is analyzing resume...");
            btnAnalyze.setEnabled(false);

            GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
                @Override
                public void onSuccess(String response) {
                    if (isFinishing()) return;
                    btnAnalyze.setEnabled(true);
                    tvReport.setText(response);
                }

                @Override
                public void onError(String error) {
                    if (isFinishing()) return;
                    btnAnalyze.setEnabled(true);
                    tvReport.setText("Error: " + error);
                }
            });
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
