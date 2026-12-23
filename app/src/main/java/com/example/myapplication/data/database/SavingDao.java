package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface SavingDao {
    @Query("SELECT * FROM saving_goals")
    List<SavingGoalEntity> getAllGoals();

    @Query("SELECT * FROM saving_goals WHERE goalType = :type")
    SavingGoalEntity getGoalByType(String type);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertGoal(SavingGoalEntity goal);

    @Update
    void updateGoal(SavingGoalEntity goal);

    @Query("SELECT * FROM saving_transactions ORDER BY id DESC")
    List<SavingTransactionEntity> getAllTransactions();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertTransaction(SavingTransactionEntity transaction);

    @Delete
    void deleteTransaction(SavingTransactionEntity transaction);
}
