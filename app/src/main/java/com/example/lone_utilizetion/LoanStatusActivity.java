package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class LoanStatusActivity extends AppCompatActivity {

    private TextView tvNoApplications, tvApplicationId, tvApplicationDate, tvLoanAmount, tvLoanType, tvApplicationStatus;
    private LinearLayout layoutApplicationDetails, cardApplicationStatus;
    private Button btnBack, btnCheckNewStatus, btnApplyNewLoan;

    // Timeline indicators
    private TextView timelineUnderReview, timelineDocumentVerification, timelineApproval;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_status); // Make sure this matches your XML filename

        sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        initializeViews();
        setupClickListeners();
        loadLoanStatusData();

        Toast.makeText(this, "Loading loan status...", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            // Main containers
            tvNoApplications = findViewById(R.id.tvNoApplications);
            layoutApplicationDetails = findViewById(R.id.layoutApplicationDetails);
            cardApplicationStatus = findViewById(R.id.cardApplicationStatus);

            // Application details
            tvApplicationId = findViewById(R.id.tvApplicationId);
            tvApplicationDate = findViewById(R.id.tvApplicationDate);
            tvLoanAmount = findViewById(R.id.tvLoanAmount);
            tvLoanType = findViewById(R.id.tvLoanType);
            tvApplicationStatus = findViewById(R.id.tvApplicationStatus);

            // Timeline indicators
            timelineUnderReview = findViewById(R.id.timelineUnderReview);
            timelineDocumentVerification = findViewById(R.id.timelineDocumentVerification);
            timelineApproval = findViewById(R.id.timelineApproval);

            // Buttons
            btnBack = findViewById(R.id.btnBack);
            btnCheckNewStatus = findViewById(R.id.btnCheckNewStatus);
            btnApplyNewLoan = findViewById(R.id.btnApplyNewLoan);

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing views: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void setupClickListeners() {
        // Back Button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // Check Status Update Button
        btnCheckNewStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkStatusUpdate();
            }
        });

        // Apply for New Loan Button
        btnApplyNewLoan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyForNewLoan();
            }
        });
    }

    private void loadLoanStatusData() {
        boolean hasApplication = sharedPreferences.getBoolean("has_pending_application", false);

        if (hasApplication) {
            // Show application details
            tvNoApplications.setVisibility(View.GONE);
            layoutApplicationDetails.setVisibility(View.VISIBLE);
            cardApplicationStatus.setVisibility(View.VISIBLE);

            // Load application data
            String applicationId = sharedPreferences.getString("last_application_id", "APP" + System.currentTimeMillis());
            String applicationDate = sharedPreferences.getString("application_date", new SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(new Date()));
            String loanAmount = sharedPreferences.getString("loan_amount", "₹50,000");
            String loanType = sharedPreferences.getString("loan_type", "Personal Loan");
            String applicationStatus = sharedPreferences.getString("last_application_status", "Under Review");

            // Update UI with application data
            tvApplicationId.setText("Application ID: " + applicationId);
            tvApplicationDate.setText("Applied on: " + applicationDate);
            tvLoanAmount.setText("Loan Amount: " + loanAmount);
            tvLoanType.setText("Loan Type: " + loanType);
            tvApplicationStatus.setText("Status: " + applicationStatus);

            // Update status color and timeline based on current status
            updateStatusUI(applicationStatus);

        } else {
            // No applications found
            tvNoApplications.setVisibility(View.VISIBLE);
            layoutApplicationDetails.setVisibility(View.GONE);
            cardApplicationStatus.setVisibility(View.GONE);
        }
    }

    private void updateStatusUI(String status) {
        // Reset all timeline indicators to gray first
        resetTimeline();

        // Update based on current status
        switch (status.toLowerCase()) {
            case "submitted":
                timelineUnderReview.setBackgroundResource(R.drawable.circle_orange);
                timelineUnderReview.setText("●");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
                break;

            case "under review":
                timelineUnderReview.setBackgroundResource(R.drawable.circle_green);
                timelineUnderReview.setText("✓");
                timelineDocumentVerification.setBackgroundResource(R.drawable.circle_orange);
                timelineDocumentVerification.setText("●");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
                break;

            case "document verification":
                timelineUnderReview.setBackgroundResource(R.drawable.circle_green);
                timelineUnderReview.setText("✓");
                timelineDocumentVerification.setBackgroundResource(R.drawable.circle_green);
                timelineDocumentVerification.setText("✓");
                timelineApproval.setBackgroundResource(R.drawable.circle_orange);
                timelineApproval.setText("●");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_light));
                break;

            case "approved":
                timelineUnderReview.setBackgroundResource(R.drawable.circle_green);
                timelineUnderReview.setText("✓");
                timelineDocumentVerification.setBackgroundResource(R.drawable.circle_green);
                timelineDocumentVerification.setText("✓");
                timelineApproval.setBackgroundResource(R.drawable.circle_green);
                timelineApproval.setText("✓");
                tvApplicationStatus.setText("Status: Approved ✅");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));
                break;

            case "rejected":
                tvApplicationStatus.setText("Status: Rejected ❌");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_red_light));
                break;

            default:
                timelineUnderReview.setBackgroundResource(R.drawable.circle_orange);
                timelineUnderReview.setText("●");
                tvApplicationStatus.setBackgroundColor(getResources().getColor(android.R.color.holo_orange_light));
        }
    }

    private void resetTimeline() {
        timelineUnderReview.setBackgroundResource(R.drawable.circle_gray);
        timelineUnderReview.setText("●");
        timelineDocumentVerification.setBackgroundResource(R.drawable.circle_gray);
        timelineDocumentVerification.setText("●");
        timelineApproval.setBackgroundResource(R.drawable.circle_gray);
        timelineApproval.setText("●");
    }

    private void checkStatusUpdate() {
        Toast.makeText(this, "Checking for status updates...", Toast.LENGTH_SHORT).show();

        // Simulate status update check
        // In a real app, this would call your backend API
        new android.os.Handler().postDelayed(
                new Runnable() {
                    public void run() {
                        // For demo purposes, randomly update status
                        String[] statuses = {"Under Review", "Document Verification", "Approved"};
                        String newStatus = statuses[new java.util.Random().nextInt(statuses.length)];

                        // Save new status
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("last_application_status", newStatus);
                        editor.apply();

                        // Reload data
                        loadLoanStatusData();

                        Toast.makeText(LoanStatusActivity.this, "Status updated to: " + newStatus, Toast.LENGTH_SHORT).show();
                    }
                },
                1500); // 1.5 second delay
    }

    private void applyForNewLoan() {
        // Check if there's already a pending application
        boolean hasPendingApplication = sharedPreferences.getBoolean("has_pending_application", false);

        if (hasPendingApplication) {
            // Show confirmation dialog for new application
            androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
            builder.setTitle("Existing Application");
            builder.setMessage("You already have a loan application in progress. Would you like to apply for a new loan? Your current application will be saved.");
            builder.setPositiveButton("Apply New", new android.content.DialogInterface.OnClickListener() {
                @Override
                public void onClick(android.content.DialogInterface dialog, int which) {
                    navigateToLoanApplication();
                }
            });
            builder.setNegativeButton("Cancel", null);
            builder.show();
        } else {
            navigateToLoanApplication();
        }
    }

    private void navigateToLoanApplication() {
        Intent intent = new Intent(LoanStatusActivity.this, LoanApplicationActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning to this activity
        loadLoanStatusData();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}