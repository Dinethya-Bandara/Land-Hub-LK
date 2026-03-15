package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChangePasswordActivity extends AppCompatActivity {

    EditText etCurrentPassword, etNewPassword, etConfirmPassword;
    Button updateButton;
    ImageView btnBack;

    DatabaseHelper dbHelper;

    int userId = 1; // 🔴 TEMP — replace with logged-in user ID later

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        dbHelper = new DatabaseHelper(this);

        btnBack = findViewById(R.id.btnBack);
        etCurrentPassword = findViewById(R.id.etCurrentPassword);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        updateButton = findViewById(R.id.updateButton);

        btnBack.setOnClickListener(v -> finish());

        updateButton.setOnClickListener(v -> updatePassword());
    }

    private void updatePassword() {

        String currentPass = etCurrentPassword.getText().toString().trim();
        String newPass = etNewPassword.getText().toString().trim();
        String confirmPass = etConfirmPassword.getText().toString().trim();

        // 🔍 Validations
        if (TextUtils.isEmpty(currentPass) ||
                TextUtils.isEmpty(newPass) ||
                TextUtils.isEmpty(confirmPass)) {

            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        if (newPass.length() < 6) {
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Check current password
        boolean valid = dbHelper.checkCurrentPassword(userId, currentPass);

        if (!valid) {
            Toast.makeText(this, "Current password is incorrect", Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Update password DIRECTLY in DB
        boolean updated = dbHelper.updateUserPassword(userId, newPass);

        if (updated) {
            Toast.makeText(this, "Password updated successfully", Toast.LENGTH_SHORT).show();

            // ✅ Navigate to OTP page (UI verification only)
            startActivity(new Intent(this, OtpActivity.class));
            finish();

        } else {
            Toast.makeText(this, "Password update failed", Toast.LENGTH_SHORT).show();
        }
    }
}
