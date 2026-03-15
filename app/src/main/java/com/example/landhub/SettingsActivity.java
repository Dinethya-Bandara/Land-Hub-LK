package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SettingsActivity extends AppCompatActivity {

    // Cards
    LinearLayout profileManagement;
    LinearLayout changePassword;
    LinearLayout bluetoothSettings;
    LinearLayout notificationSettings;
    LinearLayout privacySettings;
    LinearLayout helpSupport;

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // -------- INIT VIEWS --------
        profileManagement = findViewById(R.id.layoutProfileManagement);
        changePassword = findViewById(R.id.layoutChangePassword);
        bluetoothSettings = findViewById(R.id.layoutBluetoothSettings);
        notificationSettings = findViewById(R.id.layoutNotificationSettings);
        privacySettings = findViewById(R.id.layoutPrivacySettings);
        helpSupport = findViewById(R.id.layoutHelpSupport);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        // -------- CARD CLICKS --------

        profileManagement.setOnClickListener(v ->
                startActivity(new Intent(this, ProfileManagementActivity.class)));

        changePassword.setOnClickListener(v ->
                startActivity(new Intent(this, ChangePasswordActivity.class)));

        bluetoothSettings.setOnClickListener(v ->
                startActivity(new Intent(this, BluetoothSettingsActivity.class)));

        notificationSettings.setOnClickListener(v ->
                startActivity(new Intent(this, NotificationSettingsActivity.class)));

        privacySettings.setOnClickListener(v ->
                startActivity(new Intent(this, PrivacySettingsActivity.class)));

        helpSupport.setOnClickListener(v ->
                startActivity(new Intent(this, HelpSupportActivity.class)));

        // -------- BOTTOM NAVIGATION --------
        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_add) {
                startActivity(new Intent(this, AddPropertyActivity.class));
                finish();
                return true;
            }

            // ❌ DO NOT redirect from settings to notifications
            if (id == R.id.nav_notifications) {
                return false;
            }

            if (id == R.id.nav_profile) {
                finish();
                return true;
            }

            return false;
        });
    }
}
