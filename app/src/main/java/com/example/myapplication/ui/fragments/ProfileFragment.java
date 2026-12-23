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
import com.example.myapplication.data.database.UserProfileEntity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileFragment extends Fragment {

    private TextView tvHeaderName, tvHeaderSubtitle, tvSelectedCareer, tvCareerDesc;
    private TextInputEditText etProfileName, etProfileDegree, etProfileUniversity, etProfileSkills, etProfileGoals;
    private MaterialButton btnSaveProfile, btnChangeCareer;
    private UserProfileEntity currentProfile;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvHeaderName = view.findViewById(R.id.tv_profile_header_name);
        tvHeaderSubtitle = view.findViewById(R.id.tv_profile_header_subtitle);
        tvSelectedCareer = view.findViewById(R.id.tv_profile_selected_career);
        tvCareerDesc = view.findViewById(R.id.tv_profile_career_desc);

        etProfileName = view.findViewById(R.id.et_profile_name);
        etProfileDegree = view.findViewById(R.id.et_profile_degree);
        etProfileUniversity = view.findViewById(R.id.et_profile_university);
        etProfileSkills = view.findViewById(R.id.et_profile_skills);
        etProfileGoals = view.findViewById(R.id.et_profile_goals);

        btnSaveProfile = view.findViewById(R.id.btn_save_profile);
        btnChangeCareer = view.findViewById(R.id.btn_change_career);

        loadProfile();

        btnSaveProfile.setOnClickListener(v -> saveProfile());

        btnChangeCareer.setOnClickListener(v -> {
            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new CareerExploreFragment())
                    .addToBackStack(null)
                    .commit();
        });

        return view;
    }

    private void loadProfile() {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            currentProfile = db.userDao().getProfile();
            if (currentProfile == null) {
                currentProfile = new UserProfileEntity();
                db.userDao().insertOrUpdateProfile(currentProfile);
            }

            if (tvHeaderName != null) tvHeaderName.setText(currentProfile.getName());
            if (tvHeaderSubtitle != null) tvHeaderSubtitle.setText(currentProfile.getDegree() + " • " + currentProfile.getUniversity());
            if (tvSelectedCareer != null) tvSelectedCareer.setText(currentProfile.getSelectedCareerTitle() + " (" + currentProfile.getSelectedCareerCategory() + ")");
            if (tvCareerDesc != null) tvCareerDesc.setText(currentProfile.getSelectedCareerDesc());

            if (etProfileName != null) etProfileName.setText(currentProfile.getName());
            if (etProfileDegree != null) etProfileDegree.setText(currentProfile.getDegree());
            if (etProfileUniversity != null) etProfileUniversity.setText(currentProfile.getUniversity());
            if (etProfileSkills != null) etProfileSkills.setText(currentProfile.getSkills());
            if (etProfileGoals != null) etProfileGoals.setText(currentProfile.getCareerGoals());
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Error loading profile: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void saveProfile() {
        try {
            if (currentProfile == null) currentProfile = new UserProfileEntity();

            if (etProfileName.getText() != null) currentProfile.setName(etProfileName.getText().toString().trim());
            if (etProfileDegree.getText() != null) currentProfile.setDegree(etProfileDegree.getText().toString().trim());
            if (etProfileUniversity.getText() != null) currentProfile.setUniversity(etProfileUniversity.getText().toString().trim());
            if (etProfileSkills.getText() != null) currentProfile.setSkills(etProfileSkills.getText().toString().trim());
            if (etProfileGoals.getText() != null) currentProfile.setCareerGoals(etProfileGoals.getText().toString().trim());

            AppDatabase.getInstance(requireContext()).userDao().insertOrUpdateProfile(currentProfile);
            loadProfile();
            Toast.makeText(requireContext(), "Profile updated successfully!", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Error saving profile: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
