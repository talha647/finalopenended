package com.example.myapplication.ui.activities;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.example.myapplication.data.careers.Career;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.UserProfileEntity;
import com.google.android.material.button.MaterialButton;

import java.util.Locale;

public class CareerDetailActivity extends AppCompatActivity {

    private TextView tvTitle, tvCategory, tvDesc, tvResponsibilities, tvEduSkills, tvMarket, tvPath;
    private MaterialButton btnAskAi, btnSelectCareer;
    private Career career;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_career_detail);

        career = (Career) getIntent().getSerializableExtra("career");
        if (career == null) {
            Toast.makeText(this, "Career details not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(career.getTitle());
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        tvTitle = findViewById(R.id.tv_detail_title);
        tvCategory = findViewById(R.id.tv_detail_category);
        tvDesc = findViewById(R.id.tv_detail_desc);
        tvResponsibilities = findViewById(R.id.tv_detail_responsibilities);
        tvEduSkills = findViewById(R.id.tv_detail_education_skills);
        tvMarket = findViewById(R.id.tv_detail_market);
        tvPath = findViewById(R.id.tv_detail_path);
        btnAskAi = findViewById(R.id.btn_detail_ask_ai);
        btnSelectCareer = findViewById(R.id.btn_select_career);

        tvTitle.setText(career.getTitle());
        tvCategory.setText(String.format(Locale.getDefault(), "%s • %s", career.getCategory(), career.isComputer() ? "Technology Career" : "Real-World Career"));
        tvDesc.setText(career.getDetailedDescription());
        tvResponsibilities.setText(career.getDailyResponsibilities());
        tvEduSkills.setText(String.format(Locale.getDefault(), "Education: %s\nSkills: %s", career.getRequiredEducation(), career.getRequiredSkills()));
        tvMarket.setText(String.format(Locale.getDefault(), "Salary: %s\nDemand: %s | Growth: %s\nDifficulty: %s", career.getSalaryRange(), career.getDemand(), career.getFutureGrowth(), career.getDifficulty()));
        tvPath.setText(String.format(Locale.getDefault(), "Career Path: %s\nWork Environment: %s\nAdvantages: %s\nChallenges: %s", career.getCareerPath(), career.getWorkEnvironment(), career.getAdvantages(), career.getChallenges()));

        btnAskAi.setOnClickListener(v -> {
            String prompt = "Tell me everything about becoming a " + career.getTitle() + " in the " + career.getCategory() + " category. What are the daily responsibilities, required skills, training, salary, and career growth?";
            Intent intent = new Intent(CareerDetailActivity.this, MainActivity.class);
            intent.putExtra("OPEN_AI_CHAT_PROMPT", prompt);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            finish();
        });

        btnSelectCareer.setOnClickListener(v -> showSelectionConfirmationDialog());
    }

    private void showSelectionConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Add Career to Your Profile?")
                .setMessage("You selected:\n\n" + career.getTitle() + "\nCategory: " + career.getCategory() + "\n\nThis career will be added as your selected primary career and will personalize your AI career guidance. Are you sure?")
                .setPositiveButton("Confirm Selection", (dialog, which) -> {
                    try {
                        AppDatabase db = AppDatabase.getInstance(this);
                        UserProfileEntity profile = db.userDao().getProfile();
                        if (profile == null) profile = new UserProfileEntity();
                        profile.setSelectedCareerTitle(career.getTitle());
                        profile.setSelectedCareerCategory(career.getCategory());
                        profile.setSelectedCareerDesc(career.getShortDescription());
                        db.userDao().insertOrUpdateProfile(profile);

                        Toast.makeText(this, career.getTitle() + " has been added to your profile!", Toast.LENGTH_LONG).show();
                        finish();
                    } catch (Exception e) {
                        Toast.makeText(this, "Error saving career: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
