package com.example.myapplication.ui.fragments;

import android.content.Intent;
import android.net.Uri;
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

import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.SavingGoalEntity;
import com.example.myapplication.data.database.UserProfileEntity;
import com.example.myapplication.ui.activities.JobSearchActivity;
import com.example.myapplication.ui.activities.ResumeAnalyzerActivity;
import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private TextView tvWelcomeTitle, tvHomeSavingSummary;
    private ProgressBar progressHomeSaving;
    private MaterialButton btnBannerExplore, btnOpenChatGpt, btnQuickChat, btnQuickResume, btnQuickRoadmap, btnQuickInterview;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tvWelcomeTitle = view.findViewById(R.id.tv_welcome_title);
        tvHomeSavingSummary = view.findViewById(R.id.tv_home_saving_summary);
        progressHomeSaving = view.findViewById(R.id.progress_home_saving);

        btnBannerExplore = view.findViewById(R.id.btn_banner_explore);
        btnOpenChatGpt = view.findViewById(R.id.btn_open_chatgpt);
        btnQuickChat = view.findViewById(R.id.btn_quick_chat);
        btnQuickResume = view.findViewById(R.id.btn_quick_resume);
        btnQuickRoadmap = view.findViewById(R.id.btn_quick_roadmap);
        btnQuickInterview = view.findViewById(R.id.btn_quick_interview);

        loadData();

        btnBannerExplore.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new CareerExploreFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnOpenChatGpt.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/"));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(requireContext(), "Unable to open web browser. Please check your browser application.", Toast.LENGTH_SHORT).show();
            }
        });

        btnQuickChat.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_ai);
            }
        });

        btnQuickResume.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ResumeAnalyzerActivity.class));
        });

        btnQuickRoadmap.setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToTab(R.id.nav_career);
            }
        });

        btnQuickInterview.setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), JobSearchActivity.class));
        });

        return view;
    }

    private void loadData() {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            UserProfileEntity profile = db.userDao().getProfile();
            if (profile != null && profile.getName() != null) {
                tvWelcomeTitle.setText("Welcome Back, " + profile.getName() + "!");
            }

            List<SavingGoalEntity> goals = db.savingDao().getAllGoals();
            if (goals != null && !goals.isEmpty()) {
                for (SavingGoalEntity goal : goals) {
                    if ("MONTHLY".equals(goal.getGoalType())) {
                        double target = goal.getTargetAmount();
                        double saved = goal.getSavedAmount();
                        int pct = target > 0 ? (int) ((saved / target) * 100) : 0;
                        if (pct > 100) pct = 100;
                        tvHomeSavingSummary.setText(String.format(Locale.getDefault(), "Target: Rs. %.0f | Saved: Rs. %.0f (%d%%)", target, saved, pct));
                        progressHomeSaving.setProgress(pct);
                        break;
                    }
                }
            }
        } catch (Exception e) {
            // Fallback
        }
    }
}
