package com.example.lone_utilizetion;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.text.DecimalFormat;
import java.util.Calendar;

public class LoanApplicationActivity extends AppCompatActivity {

    private EditText etFullName, etEmail, etLoanAmount, etMonthlyIncome, etEmploymentDuration;
    private Spinner spinnerLoanType, spinnerEmploymentType, spinnerLoanTenure;
    private Button btnSubmitApplication, btnCalculateEMI, btnBack; // Added btnBack
    private TextView tvEMIResult, tvUserInfo;
    private SharedPreferences sharedPreferences;
    private DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_application);

        initializeViews();
        setupSpinners();
        setupClickListeners();
        loadUserData();
        setupTextWatchers();

        Toast.makeText(this, "Fill out the loan application form", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            // EditText fields
            etFullName = findViewById(R.id.etFullName);
            etEmail = findViewById(R.id.etEmail);
            etLoanAmount = findViewById(R.id.etLoanAmount);
            etMonthlyIncome = findViewById(R.id.etMonthlyIncome);
            etEmploymentDuration = findViewById(R.id.etEmploymentDuration);

            // Spinners
            spinnerLoanType = findViewById(R.id.spinnerLoanType);
            spinnerEmploymentType = findViewById(R.id.spinnerEmploymentType);
            spinnerLoanTenure = findViewById(R.id.spinnerLoanTenure);

            // Buttons
            btnSubmitApplication = findViewById(R.id.btnSubmitApplication);
            btnCalculateEMI = findViewById(R.id.btnCalculateEMI);
            btnBack = findViewById(R.id.btnBack); // Added back button

            // TextViews
            tvEMIResult = findViewById(R.id.tvEMIResult);
            tvUserInfo = findViewById(R.id.tvUserInfo);

            sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing form", Toast.LENGTH_LONG).show();
        }
    }

    private void setupSpinners() {
        // Loan Type Spinner with interest rates
        String[] loanTypes = {
                "Select Loan Type",
                "Personal Loan (10.5% - 15%)",
                "Home Loan (8.4% - 9%)",
                "Car Loan (7.5% - 9%)",
                "Education Loan (8% - 11%)",
                "Business Loan (11% - 16%)",
                "Agriculture Loan (4% - 7%)"
        };

        ArrayAdapter<String> loanTypeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, loanTypes);
        loanTypeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLoanType.setAdapter(loanTypeAdapter);

        // Employment Type Spinner
        String[] employmentTypes = {
                "Select Employment Type",
                "Salaried",
                "Self-Employed",
                "Business Owner",
                "Freelancer",
                "Student",
                "Farmer",
                "Retired"
        };

        ArrayAdapter<String> employmentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, employmentTypes);
        employmentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEmploymentType.setAdapter(employmentAdapter);

        // Loan Tenure Spinner
        String[] tenureOptions = {
                "Select Tenure",
                "6 Months",
                "1 Year",
                "2 Years",
                "3 Years",
                "5 Years",
                "7 Years",
                "10 Years"
        };

        ArrayAdapter<String> tenureAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tenureOptions);
        tenureAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerLoanTenure.setAdapter(tenureAdapter);
    }

    private void setupClickListeners() {
        // EMI Calculator Button
        btnCalculateEMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateEMI();
            }
        });

        // Submit Application Button
        btnSubmitApplication.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    showConfirmationDialog();
                }
            }
        });

        // Back Button - Added this
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void setupTextWatchers() {
        // Auto-format loan amount
        etLoanAmount.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    formatLoanAmount();
                }
            }
        });

        // Auto-format monthly income
        etMonthlyIncome.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) {
                    formatMonthlyIncome();
                }
            }
        });
    }

    private void formatLoanAmount() {
        try {
            String amountStr = etLoanAmount.getText().toString().trim();
            if (!amountStr.isEmpty()) {
                double amount = Double.parseDouble(amountStr.replace(",", ""));
                etLoanAmount.setText(decimalFormat.format(amount));
            }
        } catch (Exception e) {
            // Ignore formatting errors
        }
    }

    private void formatMonthlyIncome() {
        try {
            String incomeStr = etMonthlyIncome.getText().toString().trim();
            if (!incomeStr.isEmpty()) {
                double income = Double.parseDouble(incomeStr.replace(",", ""));
                etMonthlyIncome.setText(decimalFormat.format(income));
            }
        } catch (Exception e) {
            // Ignore formatting errors
        }
    }

    private void showConfirmationDialog() {
        String fullName = etFullName.getText().toString().trim();
        String loanAmount = etLoanAmount.getText().toString().trim();
        String loanType = spinnerLoanType.getSelectedItem().toString();
        String tenure = spinnerLoanTenure.getSelectedItem().toString();
        String employmentType = spinnerEmploymentType.getSelectedItem().toString();
        String monthlyIncome = etMonthlyIncome.getText().toString().trim();
        String employmentDuration = etEmploymentDuration.getText().toString().trim();

        String message = "📋 **Loan Application Summary**\n\n" +
                "👤 **Applicant:** " + fullName + "\n" +
                "💰 **Loan Type:** " + loanType + "\n" +
                "💵 **Amount:** ₹" + loanAmount + "\n" +
                "⏰ **Tenure:** " + tenure + "\n" +
                "💼 **Employment:** " + employmentType + "\n" +
                "📈 **Monthly Income:** ₹" + monthlyIncome + "\n" +
                "📅 **Experience:** " + employmentDuration + " years\n\n" +
                "**Do you want to submit this application?**";

        new AlertDialog.Builder(this)
                .setTitle("✅ Confirm Application")
                .setMessage(message)
                .setPositiveButton("🚀 SUBMIT APPLICATION", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        submitLoanApplication();
                    }
                })
                .setNegativeButton("✏️ EDIT DETAILS", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        Toast.makeText(LoanApplicationActivity.this, "You can modify your details", Toast.LENGTH_SHORT).show();
                    }
                })
                .show();
    }

    private void loadUserData() {
        String userName = sharedPreferences.getString("user_name", "");
        String phoneNumber = sharedPreferences.getString("phone_number", "");

        if (!userName.isEmpty()) {
            etFullName.setText(userName.replace("User_", ""));
        }

        if (tvUserInfo != null && !phoneNumber.isEmpty()) {
            String userInfo = "👤 Applying as: " + phoneNumber +
                    "\n📅 Date: " + java.text.DateFormat.getDateInstance().format(new java.util.Date());
            tvUserInfo.setText(userInfo);
        }
    }

    private void calculateEMI() {
        String amountStr = etLoanAmount.getText().toString().replace(",", "").trim();
        String tenureStr = spinnerLoanTenure.getSelectedItem().toString();
        String loanTypeStr = spinnerLoanType.getSelectedItem().toString();

        if (amountStr.isEmpty()) {
            showError("Please enter loan amount first");
            return;
        }

        if (tenureStr.equals("Select Tenure")) {
            showError("Please select loan tenure");
            return;
        }

        if (loanTypeStr.equals("Select Loan Type")) {
            showError("Please select loan type");
            return;
        }

        try {
            double principal = Double.parseDouble(amountStr);
            double annualRate = getInterestRate(loanTypeStr);
            double monthlyRate = annualRate / 12 / 100;
            int months = getMonthsFromTenure(tenureStr);

            if (months == 0) {
                showError("Please select valid tenure");
                return;
            }

            // EMI calculation formula: [P x R x (1+R)^N]/[(1+R)^N-1]
            double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
                    (Math.pow(1 + monthlyRate, months) - 1);

            double totalPayment = emi * months;
            double totalInterest = totalPayment - principal;

            String result = "📊 **EMI Breakdown**\n\n" +
                    "💰 Monthly EMI: **₹" + decimalFormat.format(emi) + "**\n" +
                    "🏦 Interest Rate: **" + annualRate + "%**\n" +
                    "💵 Total Payment: **₹" + decimalFormat.format(totalPayment) + "**\n" +
                    "📈 Total Interest: **₹" + decimalFormat.format(totalInterest) + "**\n" +
                    "⏰ Loan Tenure: **" + months + " months**";

            tvEMIResult.setText(result);
            tvEMIResult.setVisibility(View.VISIBLE);
            tvEMIResult.setBackgroundColor(getResources().getColor(android.R.color.holo_green_light));

        } catch (NumberFormatException e) {
            showError("Please enter valid loan amount");
        }
    }

    private double getInterestRate(String loanType) {
        if (loanType.contains("Personal Loan")) return 12.5;
        if (loanType.contains("Home Loan")) return 8.7;
        if (loanType.contains("Car Loan")) return 8.2;
        if (loanType.contains("Education Loan")) return 9.5;
        if (loanType.contains("Business Loan")) return 13.5;
        if (loanType.contains("Agriculture Loan")) return 5.5;
        return 10.0; // Default
    }

    private int getMonthsFromTenure(String tenure) {
        switch (tenure) {
            case "6 Months": return 6;
            case "1 Year": return 12;
            case "2 Years": return 24;
            case "3 Years": return 36;
            case "5 Years": return 60;
            case "7 Years": return 84;
            case "10 Years": return 120;
            default: return 0;
        }
    }

    private boolean validateForm() {
        boolean valid = true;

        // Reset errors
        clearErrors();

        // Full Name Validation
        if (TextUtils.isEmpty(etFullName.getText().toString().trim())) {
            etFullName.setError("Full name is required");
            valid = false;
        } else if (etFullName.getText().toString().trim().length() < 3) {
            etFullName.setError("Enter valid full name (min 3 characters)");
            valid = false;
        }

        // Email Validation
        String email = etEmail.getText().toString().trim();
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email is required");
            valid = false;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter valid email address");
            valid = false;
        }

        // Loan Amount Validation
        String loanAmount = etLoanAmount.getText().toString().replace(",", "").trim();
        if (TextUtils.isEmpty(loanAmount)) {
            etLoanAmount.setError("Loan amount is required");
            valid = false;
        } else {
            try {
                double amount = Double.parseDouble(loanAmount);
                if (amount < 5000) {
                    etLoanAmount.setError("Minimum loan amount is ₹5,000");
                    valid = false;
                } else if (amount > 5000000) {
                    etLoanAmount.setError("Maximum loan amount is ₹50,00,000");
                    valid = false;
                }
            } catch (NumberFormatException e) {
                etLoanAmount.setError("Enter valid loan amount");
                valid = false;
            }
        }

        // Monthly Income Validation
        String monthlyIncome = etMonthlyIncome.getText().toString().replace(",", "").trim();
        if (TextUtils.isEmpty(monthlyIncome)) {
            etMonthlyIncome.setError("Monthly income is required");
            valid = false;
        } else {
            try {
                double income = Double.parseDouble(monthlyIncome);
                if (income < 5000) {
                    etMonthlyIncome.setError("Minimum monthly income should be ₹5,000");
                    valid = false;
                }
            } catch (NumberFormatException e) {
                etMonthlyIncome.setError("Enter valid monthly income");
                valid = false;
            }
        }

        // Employment Duration Validation
        String employmentDuration = etEmploymentDuration.getText().toString().trim();
        if (TextUtils.isEmpty(employmentDuration)) {
            etEmploymentDuration.setError("Employment duration is required");
            valid = false;
        } else {
            try {
                int duration = Integer.parseInt(employmentDuration);
                if (duration < 0) {
                    etEmploymentDuration.setError("Enter valid duration");
                    valid = false;
                } else if (duration > 50) {
                    etEmploymentDuration.setError("Enter reasonable duration");
                    valid = false;
                }
            } catch (NumberFormatException e) {
                etEmploymentDuration.setError("Enter valid number of years");
                valid = false;
            }
        }

        // Spinner Validations
        if (spinnerLoanType.getSelectedItemPosition() == 0) {
            showError("Please select loan type");
            valid = false;
        }

        if (spinnerEmploymentType.getSelectedItemPosition() == 0) {
            showError("Please select employment type");
            valid = false;
        }

        if (spinnerLoanTenure.getSelectedItemPosition() == 0) {
            showError("Please select loan tenure");
            valid = false;
        }

        if (!valid) {
            showError("Please fix the errors above");
        }

        return valid;
    }

    private void clearErrors() {
        etFullName.setError(null);
        etEmail.setError(null);
        etLoanAmount.setError(null);
        etMonthlyIncome.setError(null);
        etEmploymentDuration.setError(null);
    }

    private void showError(String message) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void submitLoanApplication() {
        // Generate unique loan ID
        String loanId = "LN" + Calendar.getInstance().getTimeInMillis();

        // Save comprehensive application data
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("last_application_id", loanId);
        editor.putString("applicant_name", etFullName.getText().toString().trim());
        editor.putString("applicant_email", etEmail.getText().toString().trim());
        editor.putString("loan_amount", etLoanAmount.getText().toString().replace(",", ""));
        editor.putString("loan_type", spinnerLoanType.getSelectedItem().toString());
        editor.putString("employment_type", spinnerEmploymentType.getSelectedItem().toString());
        editor.putString("loan_tenure", spinnerLoanTenure.getSelectedItem().toString());
        editor.putString("monthly_income", etMonthlyIncome.getText().toString().replace(",", ""));
        editor.putString("employment_duration", etEmploymentDuration.getText().toString());
        editor.putString("application_status", "Under Review");
        editor.putString("application_date", new java.util.Date().toString());
        editor.putBoolean("has_pending_application", true);
        editor.apply();

        // Show animated success message
        showSuccessDialog(loanId);
    }

    private void showSuccessDialog(String loanId) {
        String successMessage = "🎉 **Application Submitted Successfully!**\n\n" +
                "📋 **Loan ID:** " + loanId + "\n" +
                "⏳ **Status:** Under Review\n" +
                "📅 **Applied on:** " + java.text.DateFormat.getDateTimeInstance().format(new java.util.Date()) + "\n\n" +
                "You will receive a verification call within 24 hours.";

        new AlertDialog.Builder(this)
                .setTitle("✅ Application Received")
                .setMessage(successMessage)
                .setPositiveButton("📱 CHECK STATUS", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        navigateToLoanStatus();
                    }
                })
                .setNegativeButton("🏠 GO TO DASHBOARD", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        navigateToDashboard();
                    }
                })
                .setCancelable(false)
                .show();
    }

    private void navigateToLoanStatus() {
        Intent intent = new Intent(this, LoanStatusActivity.class);
        startActivity(intent);
        finish();
    }

    private void navigateToDashboard() {
        Intent intent = new Intent(this, DashboardActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    public void onBackPressed() {
        new AlertDialog.Builder(this)
                .setTitle("Exit Application")
                .setMessage("Are you sure you want to cancel this loan application? All entered data will be lost.")
                .setPositiveButton("Yes, Exit", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .setNegativeButton("Continue Editing", null)
                .show();
    }
}