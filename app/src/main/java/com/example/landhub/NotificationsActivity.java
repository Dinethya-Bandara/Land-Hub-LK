package com.example.landhub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NotificationsActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;
    TextView txtDisabledMessage;
    View notificationScroll; // ScrollView or main content container

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        // 1️⃣ Bind views
        bottomNavigation = findViewById(R.id.bottomNavigation);
        txtDisabledMessage = findViewById(R.id.txtDisabledMessage);
        notificationScroll = findViewById(R.id.notificationScroll);

        // 2️⃣ READ SharedPreferences HERE 👇
        SharedPreferences preferences =
                getSharedPreferences("notification_prefs", MODE_PRIVATE);

        boolean notificationsEnabled =
                preferences.getBoolean("notifications_enabled", true);

        // 3️⃣ SHOW / HIDE BASED ON SETTING 👇
        if (notificationsEnabled) {
            txtDisabledMessage.setVisibility(View.GONE);
            notificationScroll.setVisibility(View.VISIBLE);
        } else {
            txtDisabledMessage.setVisibility(View.VISIBLE);
            notificationScroll.setVisibility(View.GONE);
        }

        // 4️⃣ Bottom navigation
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
                return true; // already here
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
