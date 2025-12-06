package com.example.lone_utilizetion;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.NumberFormat;
import java.util.Locale;

public class FinancialGoalsActivity extends AppCompatActivity {

    private EditText etGoalName, etGoalAmount, etTargetDate;
    private Button btnAddGoal, btnCalculate;
    private LinearLayout goalsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_financial_goals);

        initializeViews();
        loadSampleGoals();
    }

    private void initializeViews() {
        etGoalName = findViewById(R.id.etGoalName);
        etGoalAmount = findViewById(R.id.etGoalAmount);
        etTargetDate = findViewById(R.id.etTargetDate);
        btnAddGoal = findViewById(R.id.btnAddGoal);
        btnCalculate = findViewById(R.id.btnCalculate);
        goalsContainer = findViewById(R.id.goalsContainer);

        btnAddGoal.setOnClickListener(v -> addNewGoal());
        btnCalculate.setOnClickListener(v -> calculateSavingsPlan());
    }

    private void loadSampleGoals() {
        String[][] sampleGoals = {
                {"🏠 Down Payment", "500000", "24"},
                {"🚗 New Car", "300000", "18"},
                {"✈️ Vacation", "100000", "12"},
                {"📚 Education", "200000", "36"}
        };

        for (String[] goal : sampleGoals) {
            addGoalCard(goal[0], Double.parseDouble(goal[1]), Integer.parseInt(goal[2]));
        }
    }

    private void addNewGoal() {
        String name = etGoalName.getText().toString();
        String amountStr = etGoalAmount.getText().toString();
        String monthsStr = etTargetDate.getText().toString();

        if (name.isEmpty() || amountStr.isEmpty() || monthsStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            int months = Integer.parseInt(monthsStr);

            addGoalCard(name, amount, months);

            // Clear inputs
            etGoalName.setText("");
            etGoalAmount.setText("");
            etTargetDate.setText("");

            Toast.makeText(this, "Goal added successfully!", Toast.LENGTH_SHORT).show();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
        }
    }

    private void addGoalCard(String name, double amount, int months) {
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

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));
        double monthlySaving = amount / months;

        TextView tvGoal = new TextView(this);
        tvGoal.setText(name + " - " + format.format(amount));
        tvGoal.setTextSize(16);
        tvGoal.setTypeface(null, android.graphics.Typeface.BOLD);
        card.addView(tvGoal);

        TextView tvDetails = new TextView(this);
        tvDetails.setText(String.format(
                "Target: %d months\nMonthly Saving: %s",
                months, format.format(monthlySaving)
        ));
        tvDetails.setTextSize(12);
        tvDetails.setPadding(0, 8, 0, 0);
        card.addView(tvDetails);

        // Progress bar (simplified)
        TextView tvProgress = new TextView(this);
        tvProgress.setText("🔵 Goal in progress...");
        tvProgress.setTextSize(10);
        tvProgress.setPadding(0, 8, 0, 0);
        card.addView(tvProgress);

        goalsContainer.addView(card);
    }

    private void calculateSavingsPlan() {
        Toast.makeText(this, "Savings plan calculated! Check your goals.", Toast.LENGTH_SHORT).show();
    }
}