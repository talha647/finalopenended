package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface SavedItemDao {
    @Query("SELECT * FROM saved_items ORDER BY timestamp DESC")
    List<SavedItemEntity> getAllSavedItems();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertSavedItem(SavedItemEntity item);

    @Delete
    void deleteSavedItem(SavedItemEntity item);
}
