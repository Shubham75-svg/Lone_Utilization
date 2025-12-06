package com.example.lone_utilizetion;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class VerificationSuccessActivity extends AppCompatActivity {

    private Button btnDone;
    private TextView tvSuccessMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verification_success);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        btnDone = findViewById(R.id.btnDone);
        tvSuccessMessage = findViewById(R.id.tvSuccessMessage);

        // Customize success message based on context
        tvSuccessMessage.setText("Your photo has been submitted for verification and is now awaiting approval.");
    }

    private void setupClickListeners() {
        btnDone.setOnClickListener(v -> {
            navigateToDashboard();
        });
    }

    private void navigateToDashboard() {
        Intent intent = new Intent(VerificationSuccessActivity.this, VerificationDashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        navigateToDashboard();
    }
}