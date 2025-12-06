package com.example.lone_utilizetion;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FinancialEducationActivity extends AppCompatActivity {

    private Button btnBack;
    private LinearLayout coursesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_financial_education); // Make sure this matches your XML filename

        initializeViews();
        loadEducationalContent();

        Toast.makeText(this, "Learn and grow financially!", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        try {
            btnBack = findViewById(R.id.btnBack);
            coursesContainer = findViewById(R.id.coursesContainer);

            btnBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    onBackPressed();
                }
            });
        } catch (Exception e) {
            Toast.makeText(this, "Error initializing views", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadEducationalContent() {
        try {
            String[][] courses = {
                    {"💰 Basic Budgeting", "Learn to create and maintain a personal budget"},
                    {"💳 Understanding Credit", "How credit scores work and how to improve them"},
                    {"📈 Investment Basics", "Introduction to stocks, mutual funds, and SIP"},
                    {"🏠 Home Loan Guide", "Everything about home loans and mortgages"},
                    {"🚀 Debt Management", "Strategies to pay off debt efficiently"},
                    {"🛡️ Insurance Planning", "Importance of life and health insurance"},
                    {"🎯 Retirement Planning", "Plan for your golden years"},
                    {"💸 Tax Saving", "Legal ways to save on taxes"}
            };

            for (String[] course : courses) {
                addCourseCard(course[0], course[1]);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error loading courses", Toast.LENGTH_SHORT).show();
        }
    }

    private void addCourseCard(String title, String description) {
        try {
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

            // Course Title
            TextView tvTitle = new TextView(this);
            tvTitle.setText(title);
            tvTitle.setTextSize(18);
            tvTitle.setTextColor(getResources().getColor(android.R.color.black));
            tvTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            card.addView(tvTitle);

            // Course Description
            TextView tvDesc = new TextView(this);
            tvDesc.setText(description);
            tvDesc.setTextSize(14);
            tvDesc.setTextColor(getResources().getColor(android.R.color.darker_gray));
            tvDesc.setPadding(0, 8, 0, 16);
            card.addView(tvDesc);

            // Start Learning Button
            Button btnLearn = new Button(this);
            btnLearn.setText("Start Learning");
            btnLearn.setBackgroundColor(getResources().getColor(android.R.color.holo_blue_dark));
            btnLearn.setTextColor(getResources().getColor(android.R.color.white));
            btnLearn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(FinancialEducationActivity.this,
                            "Starting: " + title, Toast.LENGTH_SHORT).show();
                }
            });

            card.addView(btnLearn);
            coursesContainer.addView(card);
        } catch (Exception e) {
            Toast.makeText(this, "Error creating course card", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}