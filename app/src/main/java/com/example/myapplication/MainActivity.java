package com.example.myapplication;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;

import com.example.myapplication.receivers.AirplaneModeReceiver;
import com.example.myapplication.receivers.BatteryReceiver;
import com.example.myapplication.receivers.BluetoothReceiver;
import com.example.myapplication.receivers.NetworkStateReceiver;
import com.example.myapplication.receivers.ScreenStateReceiver;
import com.example.myapplication.ui.fragments.AiAssistantFragment;
import com.example.myapplication.ui.fragments.CareerFragment;
import com.example.myapplication.ui.fragments.HomeFragment;
import com.example.myapplication.ui.fragments.JobsFragment;
import com.example.myapplication.ui.fragments.ProfileFragment;
import com.example.myapplication.ui.fragments.SavingGoalsFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;
    private BatteryReceiver batteryReceiver;
    private BluetoothReceiver bluetoothReceiver;
    private AirplaneModeReceiver airplaneModeReceiver;
    private NetworkStateReceiver networkStateReceiver;
    private ScreenStateReceiver screenStateReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0); // Keep bottom padding for nav bar
            return insets;
        });

        bottomNavigation = findViewById(R.id.bottom_navigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                loadFragment(new HomeFragment());
                return true;
            } else if (id == R.id.nav_jobs) {
                loadFragment(new JobsFragment());
                return true;
            } else if (id == R.id.nav_ai) {
                loadFragment(new AiAssistantFragment());
                return true;
            } else if (id == R.id.nav_saving) {
                loadFragment(new SavingGoalsFragment());
                return true;
            } else if (id == R.id.nav_career) {
                loadFragment(new CareerFragment());
                return true;
            } else if (id == R.id.nav_profile) {
                loadFragment(new ProfileFragment());
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            if (getIntent() != null && getIntent().hasExtra("OPEN_AI_CHAT_PROMPT")) {
                handleAiPromptIntent(getIntent());
            } else {
                bottomNavigation.setSelectedItemId(R.id.nav_home);
            }
        }

        // Register dynamic Broadcast Receivers
        try {
            batteryReceiver = new BatteryReceiver();
            IntentFilter batteryFilter = new IntentFilter();
            batteryFilter.addAction(Intent.ACTION_BATTERY_LOW);
            batteryFilter.addAction(Intent.ACTION_POWER_CONNECTED);
            batteryFilter.addAction(Intent.ACTION_POWER_DISCONNECTED);
            registerReceiver(batteryReceiver, batteryFilter);

            bluetoothReceiver = new BluetoothReceiver();
            IntentFilter btFilter = new IntentFilter();
            btFilter.addAction(BluetoothDevice.ACTION_ACL_CONNECTED);
            btFilter.addAction(BluetoothDevice.ACTION_ACL_DISCONNECTED);
            registerReceiver(bluetoothReceiver, btFilter);

            airplaneModeReceiver = new AirplaneModeReceiver();
            registerReceiver(airplaneModeReceiver, new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED));

            networkStateReceiver = new NetworkStateReceiver();
            registerReceiver(networkStateReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));

            screenStateReceiver = new ScreenStateReceiver();
            IntentFilter screenFilter = new IntentFilter();
            screenFilter.addAction(Intent.ACTION_SCREEN_ON);
            screenFilter.addAction(Intent.ACTION_SCREEN_OFF);
            registerReceiver(screenStateReceiver, screenFilter);
        } catch (Exception ignored) {}
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleAiPromptIntent(intent);
    }

    private void handleAiPromptIntent(Intent intent) {
        if (intent != null && intent.hasExtra("OPEN_AI_CHAT_PROMPT")) {
            String prompt = intent.getStringExtra("OPEN_AI_CHAT_PROMPT");
            bottomNavigation.setSelectedItemId(R.id.nav_ai);
            AiAssistantFragment fragment = new AiAssistantFragment();
            Bundle args = new Bundle();
            args.putString("AUTO_PROMPT", prompt);
            fragment.setArguments(args);
            loadFragment(fragment);
        }
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    public void navigateToTab(int menuId) {
        bottomNavigation.setSelectedItemId(menuId);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (batteryReceiver != null) unregisterReceiver(batteryReceiver);
            if (bluetoothReceiver != null) unregisterReceiver(bluetoothReceiver);
            if (airplaneModeReceiver != null) unregisterReceiver(airplaneModeReceiver);
            if (networkStateReceiver != null) unregisterReceiver(networkStateReceiver);
            if (screenStateReceiver != null) unregisterReceiver(screenStateReceiver);
        } catch (Exception ignored) {}
    }
}
