package com.example.myapplication.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myapplication.R;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.SavedItemEntity;
import com.example.myapplication.data.database.UserProfileEntity;
import com.example.myapplication.network.GeminiApiService;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class SkillGapFragment extends Fragment {

    private TextInputEditText etTargetRole;
    private MaterialButton btnAnalyzeGap;
    private TextView tvSkillGapResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_skill_gap, container, false);

        etTargetRole = view.findViewById(R.id.et_target_role);
        btnAnalyzeGap = view.findViewById(R.id.btn_analyze_gap);
        tvSkillGapResult = view.findViewById(R.id.tv_skill_gap_result);

        btnAnalyzeGap.setOnClickListener(v -> performSkillGapAnalysis());

        return view;
    }

    private void performSkillGapAnalysis() {
        String targetRole = etTargetRole.getText() != null ? etTargetRole.getText().toString().trim() : "";
        if (targetRole.isEmpty()) {
            targetRole = "Senior Android Software Engineer";
        }

        String userSkills = "Java, Android, XML, Room, Git";
        try {
            UserProfileEntity profile = AppDatabase.getInstance(requireContext()).userDao().getProfile();
            if (profile != null && profile.getSkills() != null) {
                userSkills = profile.getSkills();
            }
        } catch (Exception ignored) {}

        String prompt = "Compare my current skills (" + userSkills + ") with the requirements for a " + targetRole + ". " +
                "List: 1. Matching skills, 2. Missing critical skills, 3. Estimated match percentage, 4. Step-by-step learning recommendations to bridge the gap.";

        tvSkillGapResult.setText("AI is analyzing your skill gap and preparing learning roadmap...");
        btnAnalyzeGap.setEnabled(false);

        String finalTargetRole = targetRole;
        GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
            @Override
            public void onSuccess(String response) {
                if (!isAdded()) return;
                btnAnalyzeGap.setEnabled(true);
                tvSkillGapResult.setText(response);

                // Save to saved items
                try {
                    AppDatabase.getInstance(requireContext()).savedItemDao().insertSavedItem(
                            new SavedItemEntity(
                                    "Skill Gap: " + finalTargetRole, response, "roadmap", System.currentTimeMillis()
                            )
                    );
                } catch (Exception ignored) {}
            }

            @Override
            public void onError(String error) {
                if (!isAdded()) return;
                btnAnalyzeGap.setEnabled(true);
                tvSkillGapResult.setText("Error: " + error);
            }
        });
    }
}
