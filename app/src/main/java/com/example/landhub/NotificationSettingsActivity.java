package com.example.landhub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NotificationSettingsActivity extends AppCompatActivity {

    private Switch switchEnableAll;
    private Switch switchPropertyAlerts;
    private Switch switchAdminAnnouncements;

    private SharedPreferences preferences;
    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notificationsettings);

        // ---------------------------
        // SharedPreferences
        // ---------------------------
        preferences = getSharedPreferences("notification_prefs", MODE_PRIVATE);

        // ---------------------------
        // Switches
        // ---------------------------
        switchEnableAll = findViewById(R.id.switchEnableAll);
        switchPropertyAlerts = findViewById(R.id.switchPropertyAlerts);
        switchAdminAnnouncements = findViewById(R.id.switchAdminAnnouncements);

        // Load saved states
        boolean notificationsEnabled =
                preferences.getBoolean("notifications_enabled", true);
        boolean propertyAlertsEnabled =
                preferences.getBoolean("property_alerts", true);
        boolean adminAnnouncementsEnabled =
                preferences.getBoolean("admin_announcements", true);

        switchEnableAll.setChecked(notificationsEnabled);
        switchPropertyAlerts.setChecked(propertyAlertsEnabled);
        switchAdminAnnouncements.setChecked(adminAnnouncementsEnabled);

        // ---------------------------
        // Enable All Notifications
        // ---------------------------
        switchEnableAll.setOnCheckedChangeListener((buttonView, isChecked) -> {

            // ONLY SAVE VALUE — NO NAVIGATION
            preferences.edit()
                    .putBoolean("notifications_enabled", isChecked)
                    .apply();

            Toast.makeText(
                    this,
                    isChecked
                            ? "Notifications enabled"
                            : "Notifications disabled",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // ---------------------------
        // Property Alerts
        // ---------------------------
        switchPropertyAlerts.setOnCheckedChangeListener((buttonView, isChecked) ->
                preferences.edit()
                        .putBoolean("property_alerts", isChecked)
                        .apply()
        );

        // ---------------------------
        // Admin Announcements
        // ---------------------------
        switchAdminAnnouncements.setOnCheckedChangeListener((buttonView, isChecked) ->
                preferences.edit()
                        .putBoolean("admin_announcements", isChecked)
                        .apply()
        );

        // ---------------------------
        // Bottom Navigation (ONLY place navigation happens)
        // ---------------------------
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Highlight Notifications tab (since this belongs to notifications)
        bottomNavigation.setSelectedItemId(R.id.nav_notifications);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            if (id == R.id.nav_add) {
                startActivity(new Intent(this, AddPropertyActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            if (id == R.id.nav_notifications) {
                // Explicit navigation ONLY when user taps bottom nav
                startActivity(new Intent(this, NotificationsActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });
    }
}
