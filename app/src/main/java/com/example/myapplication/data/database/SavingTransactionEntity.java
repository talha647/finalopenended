package com.example.myapplication.data.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "saving_transactions")
public class SavingTransactionEntity {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private long goalId;
    private double amount;
    private String date;
    private String category; // Monthly Saving, Emergency, Career, etc.
    private String note;

    public SavingTransactionEntity(long goalId, double amount, String date, String category, String note) {
        this.goalId = goalId;
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.note = note;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getGoalId() { return goalId; }
    public void setGoalId(long goalId) { this.goalId = goalId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
