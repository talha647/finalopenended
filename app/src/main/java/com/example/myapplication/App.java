package com.example.myapplication;

import android.app.Application;
import com.example.myapplication.data.database.AppDatabase;

public class App extends Application {
    private static App instance;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        // Initialize Room Database instance
        AppDatabase.getInstance(this);
    }

    public static App getInstance() {
        return instance;
    }
}
