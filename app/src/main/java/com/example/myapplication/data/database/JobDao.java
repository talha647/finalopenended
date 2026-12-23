package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface JobDao {
    @Query("SELECT * FROM jobs")
    List<JobEntity> getAllJobs();

    @Query("SELECT * FROM jobs WHERE isSaved = 1")
    List<JobEntity> getSavedJobs();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertJob(JobEntity job);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAllJobs(List<JobEntity> jobs);

    @Update
    void updateJob(JobEntity job);

    @Delete
    void deleteJob(JobEntity job);
}
