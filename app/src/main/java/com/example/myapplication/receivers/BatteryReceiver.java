package com.example.myapplication.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class BatteryReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) return;

        if (action.equals(Intent.ACTION_BATTERY_LOW)) {
            Toast.makeText(context, "Battery is low! Consider pausing heavy AI tasks.", Toast.LENGTH_LONG).show();
        } else if (action.equals(Intent.ACTION_POWER_CONNECTED)) {
            Toast.makeText(context, "Power connected. Charging...", Toast.LENGTH_SHORT).show();
        } else if (action.equals(Intent.ACTION_POWER_DISCONNECTED)) {
            Toast.makeText(context, "Power disconnected.", Toast.LENGTH_SHORT).show();
        }
    }
}
