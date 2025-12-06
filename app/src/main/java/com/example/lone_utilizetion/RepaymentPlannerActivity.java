package com.example.lone_utilizetion;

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

public class RepaymentPlannerActivity extends AppCompatActivity {

    private EditText etOutstandingAmount, etCurrentEMI, etExtraPayment;
    private Button btnGeneratePlan, btnBack;
    private LinearLayout planContainer;
    private NumberFormat currencyFormat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_repayment_planner);

        initializeViews();
        currencyFormat = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
    }

    private void initializeViews() {
        etOutstandingAmount = findViewById(R.id.etOutstandingAmount);
        etCurrentEMI = findViewById(R.id.etCurrentEMI);
        etExtraPayment = findViewById(R.id.etExtraPayment);
        btnGeneratePlan = findViewById(R.id.btnGeneratePlan);
        btnBack = findViewById(R.id.btnBack);
        planContainer = findViewById(R.id.planContainer);

        btnGeneratePlan.setOnClickListener(v -> generateRepaymentPlan());
        btnBack.setOnClickListener(v -> onBackPressed());
    }

    private void generateRepaymentPlan() {
        if (!validateInputs()) {
            Toast.makeText(this, "Please fill all fields correctly", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double outstanding = Double.parseDouble(etOutstandingAmount.getText().toString());
            double emi = Double.parseDouble(etCurrentEMI.getText().toString());
            double extra = Double.parseDouble(etExtraPayment.getText().toString());

            planContainer.removeAllViews();

            // Calculate different scenarios
            calculateScenario(outstanding, emi, 0, "Current Plan");
            calculateScenario(outstanding, emi, extra, "With Extra Payment");
            calculateScenario(outstanding, emi + (emi * 0.1), 0, "10% Higher EMI");

            Toast.makeText(this, "Repayment plans generated!", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean validateInputs() {
        if (TextUtils.isEmpty(etOutstandingAmount.getText().toString())) {
            etOutstandingAmount.setError("Enter outstanding amount");
            return false;
        }
        if (TextUtils.isEmpty(etCurrentEMI.getText().toString())) {
            etCurrentEMI.setError("Enter current EMI");
            return false;
        }
        if (TextUtils.isEmpty(etExtraPayment.getText().toString())) {
            etExtraPayment.setError("Enter extra payment (0 if none)");
            return false;
        }
        return true;
    }

    private void calculateScenario(double outstanding, double emi, double extra, String title) {
        double totalEMI = emi + extra;
        int months = (int) Math.ceil(outstanding / totalEMI);
        double totalPaid = months * totalEMI;
        double interestSaved = Math.max(0, (outstanding * 0.12 * (months/12.0)) - (totalPaid - outstanding));

        addPlanCard(title, months, totalPaid, interestSaved, totalEMI);
    }

    private void addPlanCard(String title, int months, double totalPaid, double interestSaved, double monthlyPayment) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackgroundResource(R.drawable.card_background);
        card.setPadding(20, 20, 20, 20);

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 12);
        card.setLayoutParams(params);

        // Plan Title
        TextView tvTitle = new TextView(this);
        tvTitle.setText(title);
        tvTitle.setTextSize(16);
        tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
        tvTitle.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
        card.addView(tvTitle);

        // Plan Details
        String details = String.format(
                "Monthly Payment: %s\n" +
                        "Loan Term: %d months\n" +
                        "Total Amount: %s\n" +
                        "Interest Saved: %s",
                currencyFormat.format(monthlyPayment),
                months,
                currencyFormat.format(totalPaid),
                currencyFormat.format(interestSaved)
        );

        TextView tvDetails = new TextView(this);
        tvDetails.setText(details);
        tvDetails.setTextSize(12);
        tvDetails.setPadding(0, 8, 0, 0);
        tvDetails.setTextColor(getResources().getColor(android.R.color.darker_gray));
        card.addView(tvDetails);

        planContainer.addView(card);
    }
}