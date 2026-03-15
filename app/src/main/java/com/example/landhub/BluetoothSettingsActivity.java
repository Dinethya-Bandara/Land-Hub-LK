package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class BluetoothSettingsActivity extends AppCompatActivity {

    private Switch switchBluetooth, switchDiscoverable;
    private Button btnClear;
    private BottomNavigationView bottomNavigation;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bluetooth_settings);

        // ---------- INIT ----------
        toolbar = findViewById(R.id.toolbar);
        switchBluetooth = findViewById(R.id.switchBluetooth);
        switchDiscoverable = findViewById(R.id.switchDiscoverable);
        btnClear = findViewById(R.id.btnClear);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        // ---------- TOOLBAR BACK ----------
        toolbar.setNavigationOnClickListener(v -> {
            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
            finish();
        });

        // ---------- CLEAR BLUETOOTH DATA ----------
        btnClear.setOnClickListener(v -> {
            switchBluetooth.setChecked(false);
            switchDiscoverable.setChecked(false);
        });

        // ---------- BOTTOM NAVIGATION ----------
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

            if (id == R.id.nav_notifications) {
                startActivity(new Intent(this, NotificationsActivity.class));
                finish();
                return true;
            }

            if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }

            return false;
        });
    }
}
