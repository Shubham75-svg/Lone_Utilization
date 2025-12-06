package com.example.lone_utilizetion;

import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class LoanCalculatorActivity extends AppCompatActivity {

    private EditText etLoanAmount, etInterestRate, etLoanTenure;
    private Button btnCalculate, btnReset, btnCompareLoans, btnBack;
    private TextView tvEMIResult, tvTotalInterest, tvTotalPayment, tvBreakdown;
    private LinearLayout resultsSection, comparisonLayout;

    private NumberFormat currencyFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_calculator);

        initializeViews();
        setupClickListeners();

        currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

        Toast.makeText(this, "Plan your loan repayments wisely!", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        // Initialize input fields
        etLoanAmount = findViewById(R.id.etLoanAmount);
        etInterestRate = findViewById(R.id.etInterestRate);
        etLoanTenure = findViewById(R.id.etLoanTenure);

        // Initialize buttons
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        btnCompareLoans = findViewById(R.id.btnCompareLoans);
        btnBack = findViewById(R.id.btnBack);

        // Initialize result views
        tvEMIResult = findViewById(R.id.tvEMIResult);
        tvTotalInterest = findViewById(R.id.tvTotalInterest);
        tvTotalPayment = findViewById(R.id.tvTotalPayment);
        tvBreakdown = findViewById(R.id.tvBreakdown);

        // Initialize layout sections
        resultsSection = findViewById(R.id.resultsSection);
        comparisonLayout = findViewById(R.id.comparisonLayout);
    }

    private void setupClickListeners() {
        // Calculate Button
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateEMI();
            }
        });

        // Reset Button
        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetCalculator();
            }
        });

        // Compare Loans Button
        btnCompareLoans.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareDifferentLoans();
            }
        });

        // Back Button
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
    }

    private void calculateEMI() {
        if (validateInputs()) {
            try {
                double loanAmount = Double.parseDouble(etLoanAmount.getText().toString());
                double interestRate = Double.parseDouble(etInterestRate.getText().toString());
                int loanTenure = Integer.parseInt(etLoanTenure.getText().toString());

                // Create calculator instance
                LoanCalculator calculator = new LoanCalculator(loanAmount, interestRate, loanTenure);

                // Display results
                displayResults(calculator);
                showSavingsTips(calculator);

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private boolean validateInputs() {
        boolean isValid = true;

        if (TextUtils.isEmpty(etLoanAmount.getText().toString())) {
            etLoanAmount.setError("Enter loan amount");
            isValid = false;
        } else {
            double amount = Double.parseDouble(etLoanAmount.getText().toString());
            if (amount <= 0) {
                etLoanAmount.setError("Amount must be greater than 0");
                isValid = false;
            }
        }

        if (TextUtils.isEmpty(etInterestRate.getText().toString())) {
            etInterestRate.setError("Enter interest rate");
            isValid = false;
        } else {
            double rate = Double.parseDouble(etInterestRate.getText().toString());
            if (rate <= 0 || rate > 100) {
                etInterestRate.setError("Rate must be between 0.1 and 100");
                isValid = false;
            }
        }

        if (TextUtils.isEmpty(etLoanTenure.getText().toString())) {
            etLoanTenure.setError("Enter loan tenure");
            isValid = false;
        } else {
            int tenure = Integer.parseInt(etLoanTenure.getText().toString());
            if (tenure <= 0 || tenure > 360) {
                etLoanTenure.setError("Tenure must be between 1 and 360 months");
                isValid = false;
            }
        }

        return isValid;
    }

    private void displayResults(LoanCalculator calculator) {
        double emi = calculator.getEmi();
        double totalInterest = calculator.getTotalInterest();
        double totalPayment = calculator.getTotalPayment();
        double loanAmount = calculator.getLoanAmount();

        // Format and display results
        tvEMIResult.setText("Monthly EMI: " + currencyFormat.format(emi));
        tvTotalInterest.setText("Total Interest: " + currencyFormat.format(totalInterest));
        tvTotalPayment.setText("Total Payment: " + currencyFormat.format(totalPayment));

        // Create detailed breakdown
        double interestRatio = (totalInterest / loanAmount) * 100;
        String breakdown = String.format(
                "📊 Loan Breakdown:\n\n" +
                        "• Principal Amount: %s\n" +
                        "• Total Interest: %s\n" +
                        "• Loan Tenure: %d months\n" +
                        "• Interest to Principal Ratio: %.1f%%\n" +
                        "• Effective Cost: %.1f%% of loan amount",
                currencyFormat.format(loanAmount),
                currencyFormat.format(totalInterest),
                calculator.getLoanTenure(),
                interestRatio,
                interestRatio
        );

        tvBreakdown.setText(breakdown);

        // Show results section
        resultsSection.setVisibility(View.VISIBLE);
    }

    private void compareDifferentLoans() {
        if (!validateInputs()) {
            Toast.makeText(this, "Please fill all fields first", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double baseAmount = Double.parseDouble(etLoanAmount.getText().toString());
            int baseTenure = Integer.parseInt(etLoanTenure.getText().toString());

            // Clear previous comparisons
            comparisonLayout.removeAllViews();
            comparisonLayout.setVisibility(View.VISIBLE);

            // Compare different interest rates
            double[] interestRates = {8.0, 10.0, 12.0, 15.0, 18.0};

            for (double rate : interestRates) {
                LoanCalculator compCalculator = new LoanCalculator(baseAmount, rate, baseTenure);
                addComparisonCard(compCalculator, rate);
            }

            Toast.makeText(this, "Comparing " + interestRates.length + " loan options", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void addComparisonCard(LoanCalculator calculator, double interestRate) {
        // Create card layout
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.card_background);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 12);
        card.setLayoutParams(params);
        card.setPadding(16, 16, 16, 16);

        // Interest Rate
        TextView tvRate = new TextView(this);
        tvRate.setText("🏷️ Interest Rate: " + interestRate + "%");
        tvRate.setTextSize(16);
        tvRate.setTextColor(Color.BLUE);
        tvRate.setTypeface(null, android.graphics.Typeface.BOLD);
        card.addView(tvRate);

        // Monthly EMI
        TextView tvEMI = new TextView(this);
        tvEMI.setText("💰 Monthly EMI: " + currencyFormat.format(calculator.getEmi()));
        tvEMI.setTextSize(14);
        tvEMI.setTextColor(Color.DKGRAY);
        tvEMI.setPadding(0, 8, 0, 0);
        card.addView(tvEMI);

        // Total Payment
        TextView tvTotal = new TextView(this);
        tvTotal.setText("💳 Total Payment: " + currencyFormat.format(calculator.getTotalPayment()));
        tvTotal.setTextSize(14);
        tvTotal.setTextColor(Color.DKGRAY);
        tvTotal.setPadding(0, 4, 0, 0);
        card.addView(tvTotal);

        // Total Interest
        TextView tvInterest = new TextView(this);
        tvInterest.setText("📈 Total Interest: " + currencyFormat.format(calculator.getTotalInterest()));
        tvInterest.setTextSize(12);
        tvInterest.setTextColor(Color.RED);
        tvInterest.setPadding(0, 4, 0, 0);
        card.addView(tvInterest);

        comparisonLayout.addView(card);
    }

    private void showSavingsTips(LoanCalculator calculator) {
        String tips = "";

        double interestRatio = (calculator.getTotalInterest() / calculator.getLoanAmount()) * 100;
        double emiToLoanRatio = (calculator.getEmi() / calculator.getLoanAmount()) * 100;

        if (interestRatio > 50) {
            tips = "🚨 High Interest Alert!\n\n" +
                    "• Try to negotiate for lower interest rate\n" +
                    "• Make partial prepayments when possible\n" +
                    "• Consider shorter loan tenure\n" +
                    "• Explore balance transfer options";
        } else if (emiToLoanRatio > 3) {
            tips = "💡 EMI seems high!\n\n" +
                    "• Consider extending loan tenure\n" +
                    "• Look for lower interest rate schemes\n" +
                    "• Reduce the loan amount if possible\n" +
                    "• Check your eligibility for special schemes";
        } else {
            tips = "✅ Good loan structure!\n\n" +
                    "• EMI is affordable\n" +
                    "• Interest burden is reasonable\n" +
                    "• This is a sustainable repayment plan\n" +
                    "• Continue with this option";
        }

        // Show tips as Toast
        Toast.makeText(this, tips, Toast.LENGTH_LONG).show();
    }

    private void resetCalculator() {
        // Clear input fields
        etLoanAmount.setText("");
        etInterestRate.setText("");
        etLoanTenure.setText("");

        // Clear results
        tvEMIResult.setText("Monthly EMI: --");
        tvTotalInterest.setText("Total Interest: --");
        tvTotalPayment.setText("Total Payment: --");
        tvBreakdown.setText("");

        // Hide sections
        resultsSection.setVisibility(View.GONE);
        comparisonLayout.setVisibility(View.GONE);
        comparisonLayout.removeAllViews();

        Toast.makeText(this, "Calculator reset", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}