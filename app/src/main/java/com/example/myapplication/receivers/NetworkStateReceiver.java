package com.example.myapplication.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import com.example.myapplication.network.NetworkManager;

public class NetworkStateReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        boolean connected = NetworkManager.isConnected(context);
        if (connected) {
            Toast.makeText(context, "Network / Wi-Fi Connected. Online features active.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Network / Wi-Fi Disconnected. Offline mode active.", Toast.LENGTH_SHORT).show();
        }
    }
}
