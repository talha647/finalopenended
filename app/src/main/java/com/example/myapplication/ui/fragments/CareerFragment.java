package com.example.myapplication.ui.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.R;
import com.example.myapplication.network.GeminiApiService;
import com.google.android.material.button.MaterialButton;

public class CareerFragment extends Fragment {

    private MaterialButton btnExploreCareers, btnToolSkillGap, btnToolResume, btnToolMock, btnToolCover, btnToolTracker;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_career, container, false);

        btnExploreCareers = view.findViewById(R.id.btn_tool_explore_careers);
        btnToolSkillGap = view.findViewById(R.id.btn_tool_skill_gap);
        btnToolResume = view.findViewById(R.id.btn_tool_resume);
        btnToolMock = view.findViewById(R.id.btn_tool_mock);
        btnToolCover = view.findViewById(R.id.btn_tool_cover);
        btnToolTracker = view.findViewById(R.id.btn_tool_tracker);

        btnExploreCareers.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new CareerExploreFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnToolSkillGap.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new SkillGapFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnToolResume.setOnClickListener(v -> analyzeResume());
        btnToolMock.setOnClickListener(v -> startMockInterview());
        btnToolCover.setOnClickListener(v -> generateCoverLetter());
        btnToolTracker.setOnClickListener(v -> showTrackerDialog());

        return view;
    }

    private void analyzeResume() {
        String prompt = "Analyze my resume for a Junior Android Java Developer position. Give me a resume score out of 100, top 3 strengths, 3 weaknesses, and ATS keyword recommendations.";
        GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
            @Override
            public void onSuccess(String response) {
                if (!isAdded()) return;
                new AlertDialog.Builder(requireContext())
                        .setTitle("AI Resume Analysis")
                        .setMessage(response)
                        .setPositiveButton("Close", null)
                        .show();
            }

            @Override
            public void onError(String error) {
                if (!isAdded()) return;
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void startMockInterview() {
        String prompt = "Act as a technical interviewer for a Java & Android Developer position. Ask me the first interview question.";
        GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
            @Override
            public void onSuccess(String response) {
                if (!isAdded()) return;
                new AlertDialog.Builder(requireContext())
                        .setTitle("AI Mock Interviewer")
                        .setMessage(response)
                        .setPositiveButton("Answer", (d, w) -> Toast.makeText(requireContext(), "Great! Type your answer in AI Chat.", Toast.LENGTH_LONG).show())
                        .show();
            }

            @Override
            public void onError(String error) {
                if (!isAdded()) return;
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void generateCoverLetter() {
        EditText etCompany = new EditText(requireContext());
        etCompany.setHint("Company Name (e.g. TechCorp)");

        new AlertDialog.Builder(requireContext())
                .setTitle("Generate Cover Letter")
                .setView(etCompany)
                .setPositiveButton("Generate", (dialog, which) -> {
                    String comp = etCompany.getText().toString().trim();
                    String prompt = "Generate a professional cover letter for an Android Developer position at " + (comp.isEmpty() ? "TechCorp" : comp) + " highlighting Java, XML, and Room skills.";
                    GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
                        @Override
                        public void onSuccess(String response) {
                            if (!isAdded()) return;
                            new AlertDialog.Builder(requireContext())
                                    .setTitle("Generated Cover Letter")
                                    .setMessage(response)
                                    .setPositiveButton("Copy / Close", null)
                                    .show();
                        }

                        @Override
                        public void onError(String error) {
                            if (!isAdded()) return;
                            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showTrackerDialog() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Application Tracker Info")
                .setMessage("Your job applications are tracked locally in Room database. You can apply to jobs from the Jobs tab, which automatically records your application status!")
                .setPositiveButton("OK", null)
                .show();
    }
}
