package com.example.myapplication.data.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {
        UserProfileEntity.class,
        SavingGoalEntity.class,
        SavingTransactionEntity.class,
        JobEntity.class,
        ApplicationEntity.class,
        ChatMessageEntity.class,
        SavedItemEntity.class
}, version = 2, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;
    private static final String DATABASE_NAME = "career_assistant_db";

    public abstract UserDao userDao();
    public abstract SavingDao savingDao();
    public abstract JobDao jobDao();
    public abstract ApplicationDao applicationDao();
    public abstract ChatDao chatDao();
    public abstract SavedItemDao savedItemDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            DATABASE_NAME
                    ).fallbackToDestructiveMigration().allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }
}
