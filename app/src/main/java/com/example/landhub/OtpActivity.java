package com.example.landhub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class OtpActivity extends AppCompatActivity {

    TextView tvMobile, tvResendOtp;
    EditText etOtp;
    Button btnVerify;

    String generatedOtp;
    String mobile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        // Bind views
        tvMobile = findViewById(R.id.tvMobile);
        etOtp = findViewById(R.id.etOtp);
        tvResendOtp = findViewById(R.id.tvResendOtp);
        btnVerify = findViewById(R.id.btnVerify);

        // Get mobile number from RegisterActivity
        mobile = getIntent().getStringExtra("mobile");
        tvMobile.setText(mobile);

        // Generate OTP first time
        generateOtp();

        // VERIFY BUTTON
        btnVerify.setOnClickListener(v -> {
            String enteredOtp = etOtp.getText().toString().trim();

            if (enteredOtp.isEmpty()) {
                Toast.makeText(this, "Enter OTP", Toast.LENGTH_SHORT).show();
                return;
            }

            if (enteredOtp.equals(generatedOtp)) {
                Toast.makeText(this, "OTP Verified", Toast.LENGTH_SHORT).show();

                // Go to Home
                startActivity(new Intent(OtpActivity.this, LoginActivity.class));
                finish();

            } else {
                Toast.makeText(this, "Invalid OTP", Toast.LENGTH_SHORT).show();
            }
        });

        // RESEND OTP
        tvResendOtp.setOnClickListener(v -> {
            generateOtp();
            Toast.makeText(this, "New OTP sent", Toast.LENGTH_SHORT).show();
        });
    }

    // OTP GENERATOR
    private void generateOtp() {
        Random random = new Random();
        int otp = 100000 + random.nextInt(900000); // 6 digits
        generatedOtp = String.valueOf(otp);

        // FOR TESTING ONLY (remove later)
        Toast.makeText(this, "OTP: " + generatedOtp, Toast.LENGTH_LONG).show();
    }
}
