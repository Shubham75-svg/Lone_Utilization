package com.example.lone_utilizetion;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class EmergencyFundActivity extends AppCompatActivity {

    private EditText etMonthlyExpenses, etCurrentSavings;
    private Button btnCalculate, btnBack;
    private TextView tvTargetAmount, tvMonthsToSave, tvMonthlySaving;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_fund);

        initializeViews();
    }

    private void initializeViews() {
        etMonthlyExpenses = findViewById(R.id.etMonthlyExpenses);
        etCurrentSavings = findViewById(R.id.etCurrentSavings);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnBack = findViewById(R.id.btnBack);
        tvTargetAmount = findViewById(R.id.tvTargetAmount);
        tvMonthsToSave = findViewById(R.id.tvMonthsToSave);
        tvMonthlySaving = findViewById(R.id.tvMonthlySaving);

        btnCalculate.setOnClickListener(v -> calculateEmergencyFund());
        btnBack.setOnClickListener(v -> onBackPressed());
    }

    private void calculateEmergencyFund() {
        if (TextUtils.isEmpty(etMonthlyExpenses.getText().toString())) {
            etMonthlyExpenses.setError("Enter monthly expenses");
            return;
        }

        try {
            double monthlyExpenses = Double.parseDouble(etMonthlyExpenses.getText().toString());
            double currentSavings = TextUtils.isEmpty(etCurrentSavings.getText().toString()) ?
                    0 : Double.parseDouble(etCurrentSavings.getText().toString());

            // Emergency fund = 6 months of expenses
            double targetAmount = monthlyExpenses * 6;
            double remainingAmount = Math.max(0, targetAmount - currentSavings);

            NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

            tvTargetAmount.setText("Target Emergency Fund: " + format.format(targetAmount));

            if (remainingAmount > 0) {
                int months = 12; // Default 12-month plan
                double monthlySaving = remainingAmount / months;

                tvMonthsToSave.setText("Save for: " + months + " months");
                tvMonthlySaving.setText("Monthly Saving: " + format.format(monthlySaving));
            } else {
                tvMonthsToSave.setText("🎉 You've reached your emergency fund goal!");
                tvMonthlySaving.setText("Maintain this safety net");
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }
}