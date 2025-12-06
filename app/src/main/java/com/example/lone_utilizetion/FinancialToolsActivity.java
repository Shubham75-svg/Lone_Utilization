package com.example.lone_utilizetion;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FinancialToolsActivity extends AppCompatActivity {

    private Button btnBack, btnCreditScore, btnEmergencyFund, btnFinancialGoals;
    private LinearLayout toolsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_financial_tools);

        initializeViews();
        setupClickListeners();
        loadAdditionalTools();

        Toast.makeText(this, "Financial Tools loaded!", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            // Initialize main buttons
            btnBack = findViewById(R.id.btnBack);
            btnCreditScore = findViewById(R.id.btnCreditScore);
            btnEmergencyFund = findViewById(R.id.btnEmergencyFund);
            btnFinancialGoals = findViewById(R.id.btnFinancialGoals);
            toolsContainer = findViewById(R.id.toolsContainer);

            Toast.makeText(this, "All buttons initialized successfully", Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            Toast.makeText(this, "Error initializing buttons: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void setupClickListeners() {
        // Back Button
        if (btnBack != null) {
            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
        } else {
            Toast.makeText(this, "Back button not found", Toast.LENGTH_SHORT).show();
        }

        // Credit Score Checker Button
        if (btnCreditScore != null) {
            btnCreditScore.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openCreditScoreChecker();
                }
            });
        } else {
            Toast.makeText(this, "Credit Score button not found", Toast.LENGTH_SHORT).show();
        }

        // Emergency Fund Planner Button
        if (btnEmergencyFund != null) {
            btnEmergencyFund.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openEmergencyFundPlanner();
                }
            });
        } else {
            Toast.makeText(this, "Emergency Fund button not found", Toast.LENGTH_SHORT).show();
        }

        // Financial Goals Button
        if (btnFinancialGoals != null) {
            btnFinancialGoals.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openFinancialGoals();
                }
            });
        } else {
            Toast.makeText(this, "Financial Goals button not found", Toast.LENGTH_SHORT).show();
        }
    }

    private void openCreditScoreChecker() {
        try {
            // Try to open CreditScoreActivity if it exists
            Intent intent = new Intent(this, CreditScoreActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            // If activity doesn't exist, show coming soon message
            Toast.makeText(this, "📊 Credit Score Checker - Coming Soon!", Toast.LENGTH_SHORT).show();

            // You can also show a dialog or open a web view here
            showFeaturePreview("Credit Score Checker",
                    "Check your credit score and get tips to improve it.\n\n" +
                            "Features:\n" +
                            "• Credit score simulation\n" +
                            "• Improvement tips\n" +
                            "• Score history tracking");
        }
    }

    private void openEmergencyFundPlanner() {
        try {
            // Try to open EmergencyFundActivity if it exists
            Intent intent = new Intent(this, EmergencyFundActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            // If activity doesn't exist, show coming soon message
            Toast.makeText(this, "🛡️ Emergency Fund Planner - Coming Soon!", Toast.LENGTH_SHORT).show();

            showFeaturePreview("Emergency Fund Planner",
                    "Plan and build your emergency savings.\n\n" +
                            "Features:\n" +
                            "• Calculate required emergency fund\n" +
                            "• Monthly savings plan\n" +
                            "• Progress tracking");
        }
    }

    private void openFinancialGoals() {
        try {
            // Try to open FinancialGoalsActivity if it exists
            Intent intent = new Intent(this, FinancialGoalsActivity.class);
            startActivity(intent);
        } catch (Exception e) {
            // If activity doesn't exist, show coming soon message
            Toast.makeText(this, "🎯 Financial Goals - Coming Soon!", Toast.LENGTH_SHORT).show();

            showFeaturePreview("Financial Goals",
                    "Set and track your financial objectives.\n\n" +
                            "Features:\n" +
                            "• Goal setting\n" +
                            "• Progress tracking\n" +
                            "• Milestone celebration");
        }
    }

    private void showFeaturePreview(String title, String description) {
        // Create a simple preview dialog
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle(title)
                .setMessage(description)
                .setPositiveButton("Got it", null)
                .show();
    }

    private void loadAdditionalTools() {
        try {
            // Clear existing tools
            toolsContainer.removeAllViews();

            String[][] tools = {
                    {"💰 Budget Planner", "Create and manage your monthly budget"},
                    {"📈 Investment Calculator", "Calculate investment returns and growth"},
                    {"💸 Expense Tracker", "Track and categorize your daily expenses"},
                    {"🏦 Debt Payoff Calculator", "Plan your debt repayment strategy"},
                    {"👵 Retirement Planner", "Plan for your retirement savings"}
            };

            for (String[] tool : tools) {
                addToolCard(tool[0], tool[1]);
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading additional tools", Toast.LENGTH_SHORT).show();
        }
    }

    private void addToolCard(String title, String description) {
        try {
            // Create card layout
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setBackgroundResource(R.drawable.card_background);
            card.setPadding(20, 20, 20, 20);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 16);
            card.setLayoutParams(params);

            // Tool title
            TextView tvTitle = new TextView(this);
            tvTitle.setText(title);
            tvTitle.setTextSize(16);
            tvTitle.setTextColor(getResources().getColor(android.R.color.black));
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            card.addView(tvTitle);

            // Tool description
            TextView tvDesc = new TextView(this);
            tvDesc.setText(description);
            tvDesc.setTextSize(14);
            tvDesc.setTextColor(getResources().getColor(android.R.color.darker_gray));
            tvDesc.setPadding(0, 8, 0, 16);
            card.addView(tvDesc);

            // Tool button
            Button btnTool = new Button(this);
            btnTool.setText("Explore Tool");
            btnTool.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_dark));
            btnTool.setTextColor(getResources().getColor(android.R.color.white));
            btnTool.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(FinancialToolsActivity.this,
                            title + " - Coming Soon!", Toast.LENGTH_SHORT).show();
                }
            });
            card.addView(btnTool);

            // Add card to container
            toolsContainer.addView(card);

        } catch (Exception e) {
            Toast.makeText(this, "Error creating tool card: " + title, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}