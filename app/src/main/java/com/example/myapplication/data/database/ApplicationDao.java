package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ApplicationDao {
    @Query("SELECT * FROM applications ORDER BY id DESC")
    List<ApplicationEntity> getAllApplications();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertApplication(ApplicationEntity application);

    @Update
    void updateApplication(ApplicationEntity application);

    @Delete
    void deleteApplication(ApplicationEntity application);
}
