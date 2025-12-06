package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.widget.EditText;
import android.content.DialogInterface;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import android.widget.LinearLayout;

public class ProfileActivity extends AppCompatActivity {

    // User Info Views
    private TextView tvUserName, tvUserPhone, tvUserEmail, tvMemberSince;

    // Statistics Views
    private TextView tvTotalApplications, tvApprovedLoans, tvPendingLoans;

    // Button Views
    private Button btnEditProfile, btnChangePassword, btnContactSupport, btnShareApp, btnBack;

    // Image View
    private ImageView ivProfileImage;

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);
        editor = sharedPreferences.edit();

        initializeAllViews();
        loadProfileData();
        setupAllClickListeners();

        Toast.makeText(this, "Profile Loaded Successfully!", Toast.LENGTH_SHORT).show();
    }

    private void initializeAllViews() {
        try {
            // User Info Section
            tvUserName = findViewById(R.id.tvUserName);
            tvUserPhone = findViewById(R.id.tvUserPhone);
            tvUserEmail = findViewById(R.id.tvUserEmail);
            tvMemberSince = findViewById(R.id.tvMemberSince);

            // Statistics Section
            tvTotalApplications = findViewById(R.id.tvTotalApplications);
            tvApprovedLoans = findViewById(R.id.tvApprovedLoans);
            tvPendingLoans = findViewById(R.id.tvPendingLoans);

            // Buttons Section
            btnEditProfile = findViewById(R.id.btnEditProfile);
            btnChangePassword = findViewById(R.id.btnChangePassword);
            btnContactSupport = findViewById(R.id.btnContactSupport);
            btnShareApp = findViewById(R.id.btnShareApp);
            btnBack = findViewById(R.id.btnBack);

            // Profile Image
            ivProfileImage = findViewById(R.id.ivProfileImage);

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing views: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void loadProfileData() {
        try {
            // Load basic user info with better default values
            String userName = sharedPreferences.getString("user_name", "Guest User");
            String phoneNumber = sharedPreferences.getString("phone_number", "+91 XXXXXXXXXX");
            String email = sharedPreferences.getString("email", "user@example.com");

            // Set user information
            tvUserName.setText(userName);
            tvUserPhone.setText(phoneNumber);
            tvUserEmail.setText(email);

            // Set member since date (use registration date if available)
            String registrationDate = sharedPreferences.getString("registration_date", "");
            if (registrationDate.isEmpty()) {
                String currentDate = new SimpleDateFormat("MMM yyyy", Locale.getDefault()).format(new Date());
                tvMemberSince.setText("Member since " + currentDate);
                // Save it for future use
                editor.putString("registration_date", currentDate);
                editor.apply();
            } else {
                tvMemberSince.setText("Member since " + registrationDate);
            }

            // Setup profile image with user initial
            setupProfileImage(userName);

            // Load and display loan statistics
            loadLoanStatistics();

        } catch (Exception e) {
            Toast.makeText(this, "Error loading profile information", Toast.LENGTH_SHORT).show();
        }
    }

    private void setupProfileImage(String userName) {
        try {
            // Create a simple colored circle as profile image
            ivProfileImage.setBackgroundColor(Color.parseColor("#2196F3")); // Changed to blue to match theme

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadLoanStatistics() {
        try {
            // Get loan application data from SharedPreferences
            boolean hasApplication = sharedPreferences.getBoolean("has_pending_application", false);
            String applicationStatus = sharedPreferences.getString("last_application_status", "");
            String loanId = sharedPreferences.getString("last_application_id", "");

            int totalApplications = sharedPreferences.getInt("total_applications", 0);
            int approvedLoans = sharedPreferences.getInt("approved_loans", 0);
            int pendingLoans = sharedPreferences.getInt("pending_loans", 0);

            // If no specific stats saved, calculate from application data
            if (totalApplications == 0 && hasApplication) {
                totalApplications = 1;
                if ("Approved".equalsIgnoreCase(applicationStatus)) {
                    approvedLoans = 1;
                } else if ("Under Review".equalsIgnoreCase(applicationStatus) ||
                        "Document Verification".equalsIgnoreCase(applicationStatus) ||
                        "Pending".equalsIgnoreCase(applicationStatus)) {
                    pendingLoans = 1;
                }

                // Save the calculated stats
                editor.putInt("total_applications", totalApplications);
                editor.putInt("approved_loans", approvedLoans);
                editor.putInt("pending_loans", pendingLoans);
                editor.apply();
            }

            // Update statistics display
            tvTotalApplications.setText(String.valueOf(totalApplications));
            tvApprovedLoans.setText(String.valueOf(approvedLoans));
            tvPendingLoans.setText(String.valueOf(pendingLoans));

        } catch (Exception e) {
            // Set default values if there's an error
            tvTotalApplications.setText("0");
            tvApprovedLoans.setText("0");
            tvPendingLoans.setText("0");
        }
    }

    private void setupAllClickListeners() {
        // Edit Profile Button - NOW FUNCTIONAL
        btnEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showEditProfileDialog();
            }
        });

        // Change Password Button - NOW FUNCTIONAL
        btnChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showChangePasswordDialog();
            }
        });

        // Contact Support Button
        btnContactSupport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contactCustomerSupport();
            }
        });

        // Share App Button
        btnShareApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareApplication();
            }
        });

        // Back Button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // Profile Image Click
        ivProfileImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Profile picture update coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showEditProfileDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Profile");

        // Create a vertical LinearLayout to hold all input fields
        final View dialogView = getLayoutInflater().inflate(android.R.layout.simple_list_item_1, null);
        final LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 10);

        // Name field
        final EditText etName = new EditText(this);
        etName.setHint("Full Name");
        etName.setText(sharedPreferences.getString("user_name", ""));
        etName.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS);
        layout.addView(etName);

        // Phone field
        final EditText etPhone = new EditText(this);
        etPhone.setHint("Phone Number");
        etPhone.setText(sharedPreferences.getString("phone_number", ""));
        etPhone.setInputType(InputType.TYPE_CLASS_PHONE);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 20, 0, 0);
        etPhone.setLayoutParams(params);
        layout.addView(etPhone);

        // Email field
        final EditText etEmail = new EditText(this);
        etEmail.setHint("Email Address");
        etEmail.setText(sharedPreferences.getString("email", ""));
        etEmail.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 20, 0, 0);
        etEmail.setLayoutParams(params);
        layout.addView(etEmail);

        builder.setView(layout);

        builder.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String newName = etName.getText().toString().trim();
                String newPhone = etPhone.getText().toString().trim();
                String newEmail = etEmail.getText().toString().trim();

                if (newName.isEmpty()) {
                    Toast.makeText(ProfileActivity.this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Save updated profile
                editor.putString("user_name", newName);
                editor.putString("phone_number", newPhone);
                editor.putString("email", newEmail);
                editor.apply();

                // Update UI
                tvUserName.setText(newName);
                tvUserPhone.setText(newPhone);
                tvUserEmail.setText(newEmail);

                Toast.makeText(ProfileActivity.this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showChangePasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Change Password");

        // Create a vertical LinearLayout to hold all input fields
        final LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 20, 50, 10);

        // Current Password field
        final EditText etCurrentPassword = new EditText(this);
        etCurrentPassword.setHint("Current Password");
        etCurrentPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(etCurrentPassword);

        // New Password field
        final EditText etNewPassword = new EditText(this);
        etNewPassword.setHint("New Password");
        etNewPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 20, 0, 0);
        etNewPassword.setLayoutParams(params);
        layout.addView(etNewPassword);

        // Confirm Password field
        final EditText etConfirmPassword = new EditText(this);
        etConfirmPassword.setHint("Confirm New Password");
        etConfirmPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 20, 0, 0);
        etConfirmPassword.setLayoutParams(params);
        layout.addView(etConfirmPassword);

        builder.setView(layout);

        builder.setPositiveButton("Change Password", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String currentPassword = etCurrentPassword.getText().toString().trim();
                String newPassword = etNewPassword.getText().toString().trim();
                String confirmPassword = etConfirmPassword.getText().toString().trim();

                // Basic validation
                if (currentPassword.isEmpty() || newPassword.isEmpty() || confirmPassword.isEmpty()) {
                    Toast.makeText(ProfileActivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!newPassword.equals(confirmPassword)) {
                    Toast.makeText(ProfileActivity.this, "New passwords don't match", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (newPassword.length() < 6) {
                    Toast.makeText(ProfileActivity.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                // In a real app, you would verify current password with your backend
                // For demo purposes, we'll just save the new password
                editor.putString("user_password", newPassword);
                editor.apply();

                Toast.makeText(ProfileActivity.this, "Password changed successfully!", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void contactCustomerSupport() {
        try {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
            emailIntent.setData(Uri.parse("mailto:support@loanutilization.com"));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Loan App Support Request");
            emailIntent.putExtra(Intent.EXTRA_TEXT, "Hello Support Team,\n\nI need assistance with the following:\n\n");

            startActivity(Intent.createChooser(emailIntent, "Contact Support via Email"));
        } catch (Exception e) {
            Toast.makeText(this, "No email app found. Please install an email app.", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareApplication() {
        try {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Loan Utilization App");
            String shareMessage = "Check out this amazing Loan Utilization app! " +
                    "It helps you apply for loans and track your applications easily.\n\n" +
                    "Download it now!\n\n" +
                    "App features:\n" +
                    "• Easy loan application\n" +
                    "• Track application status\n" +
                    "• Secure document upload\n" +
                    "• Real-time notifications";
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareMessage);

            startActivity(Intent.createChooser(shareIntent, "Share App via"));
        } catch (Exception e) {
            Toast.makeText(this, "Unable to share app", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning to profile
        loadProfileData();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}