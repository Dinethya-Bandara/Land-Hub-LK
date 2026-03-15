package com.example.landhub;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.appbar.MaterialToolbar;

import java.util.regex.Pattern;

public class ProfileManagementActivity extends AppCompatActivity {

    ImageView imgProfile, btnChangePhoto;
    EditText etFullName, etEmail, etContact;
    MaterialButton btnSaveProfile;
    BottomNavigationView bottomNavigation;
    MaterialToolbar toolbar;

    Uri selectedImageUri;

    // Image picker launcher (modern & safe)
    ActivityResultLauncher<String> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(),
                    uri -> {
                        if (uri != null) {
                            selectedImageUri = uri;
                            imgProfile.setImageURI(uri);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_management);

        // Bind views
        imgProfile = findViewById(R.id.imgProfile);
        btnChangePhoto = findViewById(R.id.btnChangePhoto);
        etFullName = findViewById(R.id.etFullName);
        etEmail = findViewById(R.id.etEmail);
        etContact = findViewById(R.id.etContact);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        toolbar = findViewById(R.id.profileToolbar);

        // Toolbar back button
        toolbar.setNavigationOnClickListener(v -> finish());

        // ---------------- IMAGE PICKER ----------------
        btnChangePhoto.setOnClickListener(v ->
                imagePickerLauncher.launch("image/*"));

        // ---------------- SAVE PROFILE ----------------
        btnSaveProfile.setOnClickListener(v -> saveProfile());

        // ---------------- BOTTOM NAVIGATION ----------------
        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            }

            if (id == R.id.nav_add) {
                startActivity(new Intent(this, AddPropertyActivity.class));
                return true;
            }

            if (id == R.id.nav_notifications) {
                startActivity(new Intent(this, NotificationsActivity.class));
                return true;
            }

            if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }

    // ---------------- SAVE PROFILE METHOD ----------------
    private void saveProfile() {

        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String contact = etContact.getText().toString().trim();

        // Validation
        if (fullName.isEmpty()) {
            etFullName.setError("Full name required");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Invalid email");
            return;
        }

        if (!isValidPhone(contact)) {
            etContact.setError("Invalid contact number");
            return;
        }

        // ---------------- DATABASE SAVE (PLACEHOLDER) ----------------
        /*
            Example for Firebase:
            - Upload image to Firebase Storage
            - Get image URL
            - Save name, email, contact, imageURL to users table
        */

        Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
    }

    // Phone validation (Sri Lanka + general)
    private boolean isValidPhone(String phone) {
        return Pattern.matches("^(?:7|0|(?:\\+94))[0-9]{9,10}$", phone)
                || phone.length() >= 9;
    }
}
