package com.example.myapplication.data.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

@Dao
public interface UserDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    UserProfileEntity getProfile();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertOrUpdateProfile(UserProfileEntity profile);

    @Update
    void updateProfile(UserProfileEntity profile);
}
