package com.example.myapplication.ui.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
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
import com.example.myapplication.data.database.SavingGoalEntity;
import com.example.myapplication.data.database.SavingTransactionEntity;
import com.example.myapplication.network.GeminiApiService;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SavingGoalsFragment extends Fragment {

    private TextView tvMonthlyStatus, tvYearlyStatus;
    private ProgressBar progressMonthly, progressYearly;
    private MaterialButton btnAddSaving, btnAiSavingAdvice;
    private RecyclerView recyclerSavings;
    private SavingAdapter savingAdapter;
    private List<SavingTransactionEntity> transactionList = new ArrayList<>();
    private SavingGoalEntity monthlyGoal, yearlyGoal;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_saving_goals, container, false);

        tvMonthlyStatus = view.findViewById(R.id.tv_monthly_status);
        tvYearlyStatus = view.findViewById(R.id.tv_yearly_status);
        progressMonthly = view.findViewById(R.id.progress_monthly);
        progressYearly = view.findViewById(R.id.progress_yearly);
        btnAddSaving = view.findViewById(R.id.btn_add_saving);
        btnAiSavingAdvice = view.findViewById(R.id.btn_ai_saving_advice);
        recyclerSavings = view.findViewById(R.id.recycler_savings);

        recyclerSavings.setLayoutManager(new LinearLayoutManager(requireContext()));
        savingAdapter = new SavingAdapter(transactionList);
        recyclerSavings.setAdapter(savingAdapter);

        loadGoalsAndTransactions();

        btnAddSaving.setOnClickListener(v -> showAddSavingDialog());
        btnAiSavingAdvice.setOnClickListener(v -> fetchAiSavingAdvice());

        return view;
    }

    private void loadGoalsAndTransactions() {
        try {
            AppDatabase db = AppDatabase.getInstance(requireContext());
            List<SavingGoalEntity> goals = db.savingDao().getAllGoals();
            if (goals == null || goals.isEmpty()) {
                long mId = db.savingDao().insertGoal(new SavingGoalEntity("MONTHLY", 50000.0, 15000.0, "2026-03-01", "2026-03-31", "Monthly Career Fund", false));
                long yId = db.savingDao().insertGoal(new SavingGoalEntity("YEARLY", 600000.0, 150000.0, "2026-01-01", "2026-12-31", "Yearly Wealth Goal", false));
                goals = db.savingDao().getAllGoals();
            }

            for (SavingGoalEntity g : goals) {
                if ("MONTHLY".equals(g.getGoalType())) monthlyGoal = g;
                else if ("YEARLY".equals(g.getGoalType())) yearlyGoal = g;
            }

            updateGoalUI();

            List<SavingTransactionEntity> txs = db.savingDao().getAllTransactions();
            transactionList.clear();
            if (txs != null) {
                transactionList.addAll(txs);
            }
            savingAdapter.notifyDataSetChanged();
        } catch (Exception e) {
            Toast.makeText(requireContext(), "Error loading savings: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void updateGoalUI() {
        if (monthlyGoal != null) {
            double target = monthlyGoal.getTargetAmount();
            double saved = monthlyGoal.getSavedAmount();
            double remaining = target - saved;
            if (remaining < 0) remaining = 0;
            int pct = target > 0 ? (int) ((saved / target) * 100) : 0;
            if (pct > 100) pct = 100;
            tvMonthlyStatus.setText(String.format(Locale.getDefault(), "Target: Rs. %.0f | Saved: Rs. %.0f | Remaining: Rs. %.0f", target, saved, remaining));
            progressMonthly.setProgress(pct);
        }

        if (yearlyGoal != null) {
            double target = yearlyGoal.getTargetAmount();
            double saved = yearlyGoal.getSavedAmount();
            double remaining = target - saved;
            if (remaining < 0) remaining = 0;
            int pct = target > 0 ? (int) ((saved / target) * 100) : 0;
            if (pct > 100) pct = 100;
            tvYearlyStatus.setText(String.format(Locale.getDefault(), "Target: Rs. %.0f | Saved: Rs. %.0f | Remaining: Rs. %.0f", target, saved, remaining));
            progressYearly.setProgress(pct);
        }
    }

    private void showAddSavingDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Add Saving Transaction");

        EditText input = new EditText(requireContext());
        input.setHint("Enter amount in PKR (e.g. 5000)");
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String val = input.getText().toString().trim();
            if (!val.isEmpty()) {
                try {
                    double amount = Double.parseDouble(val);
                    String date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                    AppDatabase db = AppDatabase.getInstance(requireContext());

                    if (monthlyGoal != null) {
                        monthlyGoal.setSavedAmount(monthlyGoal.getSavedAmount() + amount);
                        db.savingDao().updateGoal(monthlyGoal);
                    }
                    if (yearlyGoal != null) {
                        yearlyGoal.setSavedAmount(yearlyGoal.getSavedAmount() + amount);
                        db.savingDao().updateGoal(yearlyGoal);
                    }

                    long gId = monthlyGoal != null ? monthlyGoal.getId() : 1;
                    SavingTransactionEntity tx = new SavingTransactionEntity(gId, amount, date, "Monthly Saving", "Saved via app");
                    db.savingDao().insertTransaction(tx);

                    loadGoalsAndTransactions();
                    Toast.makeText(requireContext(), "Saving added successfully!", Toast.LENGTH_SHORT).show();
                } catch (Exception e) {
                    Toast.makeText(requireContext(), "Invalid amount", Toast.LENGTH_SHORT).show();
                }
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void fetchAiSavingAdvice() {
        String prompt = "Give me expert advice and a breakdown to achieve my monthly saving goal of Rs. 50,000 and yearly goal of Rs. 600,000 for career and personal financial growth.";
        GeminiApiService.generateAiResponse(prompt, new GeminiApiService.AiCallback() {
            @Override
            public void onSuccess(String response) {
                if (!isAdded()) return;
                new AlertDialog.Builder(requireContext())
                        .setTitle("AI Saving & Financial Advice")
                        .setMessage(response)
                        .setPositiveButton("Got It", null)
                        .show();
            }

            @Override
            public void onError(String error) {
                if (!isAdded()) return;
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Saving Adapter
    public static class SavingAdapter extends RecyclerView.Adapter<SavingAdapter.SavingViewHolder> {
        private final List<SavingTransactionEntity> transactions;

        public SavingAdapter(List<SavingTransactionEntity> transactions) {
            this.transactions = transactions;
        }

        @NonNull
        @Override
        public SavingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new SavingViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull SavingViewHolder holder, int position) {
            SavingTransactionEntity tx = transactions.get(position);
            holder.text1.setText("Rs. " + tx.getAmount() + " (" + tx.getCategory() + ")");
            holder.text2.setText("Date: " + tx.getDate() + " - " + tx.getNote());
        }

        @Override
        public int getItemCount() {
            return transactions.size();
        }

        static class SavingViewHolder extends RecyclerView.ViewHolder {
            TextView text1, text2;
            public SavingViewHolder(@NonNull View itemView) {
                super(itemView);
                text1 = itemView.findViewById(android.R.id.text1);
                text2 = itemView.findViewById(android.R.id.text2);
            }
        }
    }
}
