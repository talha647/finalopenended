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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.data.database.AppDatabase;
import com.example.myapplication.data.database.JobEntity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class JobsFragment extends Fragment {

    private TextInputEditText etJobSearch;
    private MaterialButton btnSearchJobs;
    private TextView tvJobStatus;
    private RecyclerView recyclerJobs;
    private JobAdapter jobAdapter;
    private List<JobEntity> jobList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_jobs, container, false);

        etJobSearch = view.findViewById(R.id.et_job_search);
        btnSearchJobs = view.findViewById(R.id.btn_search_jobs);
        tvJobStatus = view.findViewById(R.id.tv_job_status);
        recyclerJobs = view.findViewById(R.id.recycler_jobs);

        recyclerJobs.setLayoutManager(new LinearLayoutManager(requireContext()));
        jobAdapter = new JobAdapter(jobList, job -> {
            Toast.makeText(requireContext(), "Applied to: " + job.getTitle() + " at " + job.getCompany(), Toast.LENGTH_SHORT).show();
            job.setApplied(true);
            try {
                AppDatabase.getInstance(requireContext()).jobDao().updateJob(job);
            } catch (Exception ignored) {}
        });
        recyclerJobs.setAdapter(jobAdapter);

        loadJobs();

        btnSearchJobs.setOnClickListener(v -> {
            String query = etJobSearch.getText() != null ? etJobSearch.getText().toString().trim().toLowerCase() : "";
            filterJobs(query);
        });

        return view;
    }

    private void loadJobs() {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            List<JobEntity> storedJobs = db.jobDao().getAllJobs();
            if (storedJobs == null || storedJobs.isEmpty()) {
                // Insert demo jobs
                db.jobDao().insertJob(new JobEntity("Android Developer", "TechCorp", "Remote", "Full-time", "1-3 Years", "Develop modern Android apps in Java & Kotlin.", "Java, Android, XML, Room", false, false));
                db.jobDao().insertJob(new JobEntity("Java Software Engineer", "Global Systems", "New York", "Full-time", "2-4 Years", "Build enterprise backend services in Java Spring Boot.", "Java, SQL, REST APIs, Git", false, false));
                db.jobDao().insertJob(new JobEntity("Junior Mobile App Tester", "AppWorks", "Hybrid", "Internship", "Fresh Graduate", "Test mobile applications and report bugs.", "QA, Testing, Android, Communication", false, false));
                db.jobDao().insertJob(new JobEntity("AI Integration Specialist", "NextGen AI", "Remote", "Contract", "3+ Years", "Integrate Gemini AI and LLMs into mobile products.", "Python, Java, AI, REST APIs", false, false));
                storedJobs = db.jobDao().getAllJobs();
            }
            jobList.clear();
            if (storedJobs != null) {
                jobList.addAll(storedJobs);
            }
            jobAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Error loading jobs: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void filterJobs(String query) {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            List<JobEntity> all = db.jobDao().getAllJobs();
            jobList.clear();
            if (all != null) {
                for (JobEntity j : all) {
                    if (query.isEmpty() || j.getTitle().toLowerCase().contains(query) || j.getSkills().toLowerCase().contains(query) || j.getCompany().toLowerCase().contains(query)) {
                        jobList.add(j);
                    }
                }
            }
            jobAdapter.notifyDataSetChanged();
            tvJobStatus.setText("Found " + jobList.size() + " matching job(s).");
        } catch (Exception ignored) {}
    }

    // Inner Adapter class for Jobs
    public static class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {
        private final List<JobEntity> jobs;
        private final OnApplyClickListener listener;

        public interface OnApplyClickListener {
            void onApply(JobEntity job);
        }

        public JobAdapter(List<JobEntity> jobs, OnApplyClickListener listener) {
            this.jobs = jobs;
            this.listener = listener;
        }

        @NonNull
        @Override
        public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new JobViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
            JobEntity job = jobs.get(position);
            holder.text1.setText(job.getTitle() + " - " + job.getCompany() + " (" + job.getLocation() + ")");
            holder.text2.setText("Skills: " + job.getSkills() + (job.isApplied() ? " [APPLIED]" : ""));
            holder.itemView.setOnClickListener(v -> listener.onApply(job));
        }

        @Override
        public int getItemCount() {
            return jobs.size();
        }

        static class JobViewHolder extends RecyclerView.ViewHolder {
            TextView text1, text2;
            public JobViewHolder(@NonNull View itemView) {
                super(itemView);
                text1 = itemView.findViewById(android.R.id.text1);
                text2 = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}
