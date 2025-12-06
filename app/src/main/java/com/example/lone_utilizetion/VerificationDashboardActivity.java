package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VerificationDashboardActivity extends AppCompatActivity {

    private TextView tvUserName, tvLoanId, tvPurpose, tvStatus;
    private Button btnStartVerification, btnBack;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verification_dashboard);

        initializeViews();
        loadUserData();
        setupClickListeners();

        Toast.makeText(this, "Verification Dashboard Loaded", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            tvUserName = findViewById(R.id.tvUserName);
            tvLoanId = findViewById(R.id.tvLoanId);
            tvPurpose = findViewById(R.id.tvPurpose);
            tvStatus = findViewById(R.id.tvStatus);
            btnStartVerification = findViewById(R.id.btnStartVerification);
            btnBack = findViewById(R.id.btnBack); // Initialize back button

            sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing verification dashboard", Toast.LENGTH_LONG).show();
        }
    }

    private void loadUserData() {
        String userName = sharedPreferences.getString("user_name", "User");
        String loanId = sharedPreferences.getString("last_application_id", "ICTR-54321");
        String purpose = sharedPreferences.getString("last_loan_type", "Tractor Purchase");
        String status = sharedPreferences.getString("last_application_status", "Pending Verification");

        tvUserName.setText("Hello, " + userName);
        tvLoanId.setText("Loan ID: " + loanId);
        tvPurpose.setText("Purpose: " + purpose);
        tvStatus.setText("Status: " + status);
    }

    private void setupClickListeners() {
        // Start Verification Button
        btnStartVerification.setOnClickListener(v -> {
            navigateToCameraVerification();
        });

        // Back Button
        btnBack.setOnClickListener(v -> {
            goBackToDashboard();
        });
    }

    private void navigateToCameraVerification() {
        try {
            Intent intent = new Intent(VerificationDashboardActivity.this, CameraVerificationActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Error opening camera verification", Toast.LENGTH_SHORT).show();
        }
    }

    private void goBackToDashboard() {
        try {
            Intent intent = new Intent(VerificationDashboardActivity.this, DashboardActivity.class);
            startActivity(intent);
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Error going back", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        goBackToDashboard();
    }
}