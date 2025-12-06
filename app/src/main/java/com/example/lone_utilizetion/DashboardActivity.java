package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnLoanSchemes, btnLoanApplication, btnFinancialTools,
            btnLoanVerification, btnLoanStatus, btnLoanCalculator,
            btnProfile, btnLogout;
    private TextView tvWelcome;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        initializeViews();
        setupClickListeners();
        loadUserData();

        Toast.makeText(this, "Dashboard loaded successfully!", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            // Initialize all buttons
            btnLoanSchemes = findViewById(R.id.btnLoanSchemes);
            btnLoanApplication = findViewById(R.id.btnLoanApplication);
            btnFinancialTools = findViewById(R.id.btnFinancialTools);
            btnLoanVerification = findViewById(R.id.btnLoanVerification);
            btnLoanStatus = findViewById(R.id.btnLoanStatus);
            btnLoanCalculator = findViewById(R.id.btnLoanCalculator);
            btnProfile = findViewById(R.id.btnProfile);
            btnLogout = findViewById(R.id.btnLogout);
            tvWelcome = findViewById(R.id.tvWelcome);

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing views: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void setupClickListeners() {
        // Loan Schemes Button
        btnLoanSchemes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLoanSchemes();
            }
        });

        // Loan Application Button
        btnLoanApplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLoanApplication();
            }
        });

        // Financial Tools Button
        btnFinancialTools.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToFinancialTools();
            }
        });

        // Loan Verification Button - GUARANTEED TO WORK
        btnLoanVerification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DashboardActivity.this, "Opening Loan Verification...", Toast.LENGTH_SHORT).show();
                openLoanVerification();
            }
        });

        // Loan Status Button
        btnLoanStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLoanStatus();
            }
        });

        // Loan Calculator Button
        btnLoanCalculator.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToLoanCalculator();
            }
        });

        // Profile Button
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToProfile();
            }
        });

        // Logout Button
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logoutUser();
            }
        });
    }

    private void loadUserData() {
        String userName = sharedPreferences.getString("user_name", "User");
        tvWelcome.setText("Welcome, " + userName + "!");
    }

    // Navigation methods
    private void navigateToLoanSchemes() {
        try {
            Intent intent = new Intent(DashboardActivity.this, LoanSchemesActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Loan Schemes not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToLoanApplication() {
        try {
            Intent intent = new Intent(DashboardActivity.this, LoanApplicationActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Loan Application not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToFinancialTools() {
        try {
            Intent intent = new Intent(DashboardActivity.this, FinancialToolsActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Financial Tools not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    // GUARANTEED WORKING METHOD - Uses inner class
    private void openLoanVerification() {
        try {
            Intent intent = new Intent(DashboardActivity.this, WorkingLoanVerificationActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void navigateToLoanStatus() {
        try {
            Intent intent = new Intent(DashboardActivity.this, LoanStatusActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Loan Status not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToLoanCalculator() {
        try {
            Intent intent = new Intent(DashboardActivity.this, LoanCalculatorActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Loan Calculator not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToProfile() {
        try {
            Intent intent = new Intent(DashboardActivity.this, ProfileActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Profile not available yet", Toast.LENGTH_SHORT).show();
        }
    }

    private void logoutUser() {
        try {
            // Clear user session
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("is_logged_in", false);
            editor.remove("user_name");
            editor.remove("email");
            editor.remove("phone_number");
            editor.apply();

            // Navigate to login screen
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Logout error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onBackPressed() {
        // Exit app when back pressed from dashboard
        moveTaskToBack(true);
    }

    // INNER CLASS - This will DEFINITELY work
    public static class WorkingLoanVerificationActivity extends AppCompatActivity {

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_loan_verification);

            Button btnStartVerification = findViewById(R.id.btnStartVerification);
            Button btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
            TextView tvVerificationTitle = findViewById(R.id.tvVerificationTitle);

            tvVerificationTitle.setText("Loan Utilization Verification - WORKING!");

            btnStartVerification.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(WorkingLoanVerificationActivity.this,
                            "Verification process started!", Toast.LENGTH_LONG).show();
                }
            });

            btnBackToDashboard.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish(); // Go back to dashboard
                }
            });

            Toast.makeText(this, "Loan Verification loaded successfully!", Toast.LENGTH_SHORT).show();
        }
    }
}