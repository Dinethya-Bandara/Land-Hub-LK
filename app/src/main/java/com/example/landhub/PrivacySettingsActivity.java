package com.example.landhub;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Switch;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class PrivacySettingsActivity extends AppCompatActivity {

    Switch switchShowContact;
    RadioGroup radioGroupVisibility;
    Button btnLogoutAll;
    BottomNavigationView bottomNavigation;

    SharedPreferences prefs;

    public static final String PREFS_NAME = "privacy_settings";
    public static final String KEY_SHOW_CONTACT = "show_contact";
    public static final String KEY_CONTACT_VISIBILITY = "contact_visibility";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_privacy_settings);

        // ---------- Toolbar ----------
        Toolbar toolbar = findViewById(R.id.toolbarPrivacy);
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // ---------- Views ----------
        switchShowContact = findViewById(R.id.switchShowContact);
        radioGroupVisibility = findViewById(R.id.radioGroupVisibility);
        btnLogoutAll = findViewById(R.id.btnLogoutAll);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        loadSettings();
        setupListeners();
        setupBottomNavigation();
    }

    // ================= LOAD SAVED SETTINGS =================
    private void loadSettings() {
        boolean showContact = prefs.getBoolean(KEY_SHOW_CONTACT, true);
        String visibility = prefs.getString(KEY_CONTACT_VISIBILITY, "selling");

        switchShowContact.setChecked(showContact);

        if (visibility.equals("everyone")) {
            radioGroupVisibility.check(R.id.radioEveryone);
        } else if (visibility.equals("no_one")) {
            radioGroupVisibility.check(R.id.radioNoOne);
        } else {
            radioGroupVisibility.check(R.id.radioSelling);
        }
    }

    // ================= LISTENERS =================
    private void setupListeners() {

        switchShowContact.setOnCheckedChangeListener((buttonView, isChecked) ->
                prefs.edit().putBoolean(KEY_SHOW_CONTACT, isChecked).apply()
        );

        radioGroupVisibility.setOnCheckedChangeListener((group, checkedId) -> {
            String visibility = "selling";

            if (checkedId == R.id.radioEveryone) {
                visibility = "everyone";
            } else if (checkedId == R.id.radioNoOne) {
                visibility = "no_one";
            }

            prefs.edit().putString(KEY_CONTACT_VISIBILITY, visibility).apply();
        });

        btnLogoutAll.setOnClickListener(v -> {
            SharedPreferences session =
                    getSharedPreferences("user_session", MODE_PRIVATE);
            session.edit().clear().apply();

            Intent intent = new Intent(
                    PrivacySettingsActivity.this,
                    LoginActivity.class
            );
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }

    // ================= BOTTOM NAVIGATION =================
    private void setupBottomNavigation() {

        // Highlight profile/settings tab
        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(
                new BottomNavigationView.OnItemSelectedListener() {
                    @Override
                    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                        int id = item.getItemId();

                        if (id == R.id.nav_home) {
                            startActivity(new Intent(
                                    PrivacySettingsActivity.this,
                                    HomeActivity.class
                            ));
                            return true;
                        }

                        if (id == R.id.nav_add) {
                            startActivity(new Intent(
                                    PrivacySettingsActivity.this,
                                    AddPropertyActivity.class
                            ));
                            return true;
                        }

                        if (id == R.id.nav_notifications) {
                            startActivity(new Intent(
                                    PrivacySettingsActivity.this,
                                    NotificationsActivity.class
                            ));
                            return true;
                        }

                        if (id == R.id.nav_profile) {
                            startActivity(new Intent(
                                    PrivacySettingsActivity.this,
                                    SettingsActivity.class
                            ));
                            return true;
                        }

                        return false;
                    }
                });
    }
}
