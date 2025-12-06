package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.List;

public class LoanSchemesActivity extends AppCompatActivity {

    private LinearLayout schemesContainer;
    private Button btnBack, btnApplyNow;
    private List<LoanSchema> loanSchemes;
    private LoanSchema selectedScheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loan_schemes);

        initializeViews();
        setupClickListeners();
        loadLoanSchemes();
        displayLoanSchemes();

        Toast.makeText(this, "Browse our 0% interest loan schemes!", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        schemesContainer = findViewById(R.id.schemesContainer);
        btnBack = findViewById(R.id.btnBack);
        btnApplyNow = findViewById(R.id.btnApplyNow);

        loanSchemes = new ArrayList<>();
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnApplyNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedScheme != null) {
                    applyForSelectedScheme();
                } else {
                    Toast.makeText(LoanSchemesActivity.this, "Please select a loan scheme first", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadLoanSchemes() {
        // Add various loan schemes including 0% interest ones
        loanSchemes.add(new LoanSchema(
                "SCHEME_001",
                "Zero Interest Startup Loan",
                "Special 0% interest loan for new entrepreneurs and small business startups",
                50000,
                0.0, // 0% interest
                12,
                "Business plan required, Age 21-45",
                "Business",
                true
        ));

        loanSchemes.add(new LoanSchema(
                "SCHEME_002",
                "Student Education Loan",
                "0% interest education loan for meritorious students",
                100000,
                0.0, // 0% interest
                24,
                "Student ID required, Minimum 75% marks",
                "Education",
                true
        ));

        loanSchemes.add(new LoanSchema(
                "SCHEME_003",
                "Women Entrepreneurship Loan",
                "Special scheme for women entrepreneurs with 0% interest for first year",
                75000,
                0.0, // 0% interest for first year
                18,
                "Women entrepreneurs, Business registration",
                "Business",
                true
        ));

        loanSchemes.add(new LoanSchema(
                "SCHEME_004",
                "Agriculture Farmer Loan",
                "Low interest loan for farmers with government subsidy",
                200000,
                4.0,
                36,
                "Farmer ID, Land documents",
                "Agriculture",
                false
        ));

        loanSchemes.add(new LoanSchema(
                "SCHEME_005",
                "Personal Emergency Loan",
                "Quick personal loan for emergency situations",
                25000,
                8.5,
                12,
                "Income proof required",
                "Personal",
                false
        ));

        loanSchemes.add(new LoanSchema(
                "SCHEME_006",
                "Skill Development Loan",
                "0% interest loan for vocational training and skill development courses",
                30000,
                0.0, // 0% interest
                9,
                "Course admission proof",
                "Education",
                true
        ));
    }

    private void displayLoanSchemes() {
        schemesContainer.removeAllViews();

        for (final LoanSchema scheme : loanSchemes) {
            CardView schemeCard = createSchemeCard(scheme);
            schemesContainer.addView(schemeCard);
        }
    }

    private CardView createSchemeCard(final LoanSchema scheme) {
        // Create CardView
        CardView cardView = new CardView(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 16);
        cardView.setLayoutParams(cardParams);
        cardView.setCardElevation(8);
        cardView.setRadius(12);
        cardView.setCardBackgroundColor(Color.WHITE);
        cardView.setPadding(16, 16, 16, 16);

        // Create main layout
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        cardView.addView(layout);

        // Scheme Name with Zero Interest Badge
        LinearLayout headerLayout = new LinearLayout(this);
        headerLayout.setOrientation(LinearLayout.HORIZONTAL);
        headerLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView tvName = new TextView(this);
        tvName.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1
        ));
        tvName.setText(scheme.getName());
        tvName.setTextSize(18);
        tvName.setTextColor(Color.BLACK);
        tvName.setTypeface(null, android.graphics.Typeface.BOLD); // FIXED: Using setTypeface instead of setTextStyle
        headerLayout.addView(tvName);

        // Zero Interest Badge
        if (scheme.isZeroInterest()) {
            TextView tvZeroInterest = new TextView(this);
            tvZeroInterest.setText("0% INTEREST");
            tvZeroInterest.setTextSize(10);
            tvZeroInterest.setTextColor(Color.WHITE);
            tvZeroInterest.setPadding(8, 4, 8, 4);
            tvZeroInterest.setBackgroundColor(Color.parseColor("#4CAF50"));
            tvZeroInterest.setTypeface(null, android.graphics.Typeface.BOLD); // FIXED: Using setTypeface instead of setTextStyle
            headerLayout.addView(tvZeroInterest);
        }

        layout.addView(headerLayout);

        // Scheme Description
        TextView tvDescription = new TextView(this);
        tvDescription.setText(scheme.getDescription());
        tvDescription.setTextSize(14);
        tvDescription.setTextColor(Color.parseColor("#666666"));
        tvDescription.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        tvDescription.setPadding(0, 8, 0, 8);
        layout.addView(tvDescription);

        // Scheme Details
        addDetailRow(layout, "Max Amount:", "₹" + String.format("%,.0f", scheme.getMaxAmount()));
        addDetailRow(layout, "Interest Rate:", scheme.getInterestRate() == 0 ? "0% (Zero Interest)" : scheme.getInterestRate() + "%");
        addDetailRow(layout, "Tenure:", scheme.getTenureMonths() + " months");
        addDetailRow(layout, "Category:", scheme.getCategory());

        // Eligibility
        TextView tvEligibility = new TextView(this);
        tvEligibility.setText("Eligibility: " + scheme.getEligibility());
        tvEligibility.setTextSize(12);
        tvEligibility.setTextColor(Color.parseColor("#FF9800"));
        tvEligibility.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        tvEligibility.setPadding(0, 8, 0, 0);
        layout.addView(tvEligibility);

        // Set click listener
        cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedScheme = scheme;
                highlightSelectedCard(cardView);
                Toast.makeText(LoanSchemesActivity.this, "Selected: " + scheme.getName(), Toast.LENGTH_SHORT).show();
            }
        });

        return cardView;
    }

    private void addDetailRow(LinearLayout parent, String label, String value) {
        LinearLayout rowLayout = new LinearLayout(this);
        rowLayout.setOrientation(LinearLayout.HORIZONTAL);
        rowLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        TextView tvLabel = new TextView(this);
        tvLabel.setLayoutParams(new LinearLayout.LayoutParams(
                0,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1
        ));
        tvLabel.setText(label);
        tvLabel.setTextSize(14);
        tvLabel.setTextColor(Color.parseColor("#333333"));
        tvLabel.setTypeface(null, android.graphics.Typeface.BOLD);
        rowLayout.addView(tvLabel);

        TextView tvValue = new TextView(this);
        tvValue.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        tvValue.setText(value);
        tvValue.setTextSize(14);
        tvValue.setTextColor(Color.parseColor("#2196F3"));
        rowLayout.addView(tvValue);

        parent.addView(rowLayout);
    }

    private void highlightSelectedCard(CardView selectedCard) {
        // Reset all cards
        for (int i = 0; i < schemesContainer.getChildCount(); i++) {
            View child = schemesContainer.getChildAt(i);
            if (child instanceof CardView) {
                child.setBackgroundColor(Color.WHITE);
            }
        }

        // Highlight selected card
        selectedCard.setBackgroundColor(Color.parseColor("#E3F2FD"));
    }

    private void applyForSelectedScheme() {
        if (selectedScheme != null) {
            // Save selected scheme to SharedPreferences
            SharedPreferences sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("selected_scheme_id", selectedScheme.getId());
            editor.putString("selected_scheme_name", selectedScheme.getName());
            editor.putFloat("selected_scheme_interest", (float) selectedScheme.getInterestRate());
            editor.putFloat("selected_scheme_max_amount", (float) selectedScheme.getMaxAmount());
            editor.putInt("selected_scheme_tenure", selectedScheme.getTenureMonths());
            editor.putBoolean("is_zero_interest", selectedScheme.isZeroInterest());
            editor.apply();

            // Navigate to loan application
            Intent intent = new Intent(LoanSchemesActivity.this, LoanApplicationActivity.class);
            intent.putExtra("SCHEME_DATA", true);
            startActivity(intent);
            Toast.makeText(this, "Applying for: " + selectedScheme.getName(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}