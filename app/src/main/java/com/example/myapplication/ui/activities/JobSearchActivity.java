package com.example.myapplication.ui.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.JobEntity;
import com.example.myapplication.ui.fragments.JobsFragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class JobSearchActivity extends AppCompatActivity {

    private TextInputEditText etSearch;
    private MaterialButton btnSearch;
    private RecyclerView recyclerView;
    private JobsFragment.JobAdapter adapter;
    private List<JobEntity> jobList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_search);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Job Search Activity");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etSearch = findViewById(R.id.et_activity_job_search);
        btnSearch = findViewById(R.id.btn_activity_search);
        recyclerView = findViewById(R.id.recycler_activity_jobs);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new JobsFragment.JobAdapter(jobList, job -> {
            Toast.makeText(this, "Applied to: " + job.getTitle() + " at " + job.getCompany(), Toast.LENGTH_SHORT).show();
            job.setApplied(true);
            try {
                AppDatabase.getInstance(this).jobDao().updateJob(job);
            } catch (Exception ignored) {}
        });
        recyclerView.setAdapter(adapter);

        loadAllJobs();

        btnSearch.setOnClickListener(v -> {
            String query = etSearch.getText() != null ? etSearch.getText().toString().trim().toLowerCase() : "";
            filterJobs(query);
        });
    }

    private void loadAllJobs() {
        try {
            AppDatabase db = AppDatabase.getInstance(this);
            List<JobEntity> list = db.jobDao().getAllJobs();
            if (list == null || list.isEmpty()) {
                db.jobDao().insertJob(new JobEntity("Android Lead", "TechCorp", "Remote", "Full-time", "3+ Years", "Lead mobile app development in Java.", "Java, Android, MVVM", false, false));
                db.jobDao().insertJob(new JobEntity("Java Backend Dev", "Enterprise Soft", "New York", "Full-time", "2+ Years", "Build scalable microservices.", "Java, Spring Boot, SQL", false, false));
                list = db.jobDao().getAllJobs();
            }
            jobList.clear();
            if (list != null) jobList.addAll(list);
            adapter.notifyDataSetChanged();
        } catch (Exception ignored) {}
    }

    private void filterJobs(String query) {
        try {
            List<JobEntity> all = AppDatabase.getInstance(this).jobDao().getAllJobs();
            jobList.clear();
            if (all != null) {
                for (JobEntity j : all) {
                    if (query.isEmpty() || j.getTitle().toLowerCase().contains(query) || j.getSkills().toLowerCase().contains(query)) {
                        jobList.add(j);
                    }
                }
            }
            adapter.notifyDataSetChanged();
        } catch (Exception ignored) {}
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
