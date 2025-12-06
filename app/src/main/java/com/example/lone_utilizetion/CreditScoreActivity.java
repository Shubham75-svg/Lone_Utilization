package com.example.lone_utilizetion;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class CreditScoreActivity extends AppCompatActivity {

    private ProgressBar progressCreditScore;
    private TextView tvCreditScore, tvScoreCategory;
    private Button btnCheckScore, btnBack;
    private LinearLayout tipsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_credit_score);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        progressCreditScore = findViewById(R.id.progressCreditScore);
        tvCreditScore = findViewById(R.id.tvCreditScore);
        tvScoreCategory = findViewById(R.id.tvScoreCategory);
        btnCheckScore = findViewById(R.id.btnCheckScore);
        btnBack = findViewById(R.id.btnBack);
        tipsContainer = findViewById(R.id.tipsContainer);
    }

    private void setupClickListeners() {
        btnCheckScore.setOnClickListener(v -> checkCreditScore());
        btnBack.setOnClickListener(v -> onBackPressed());
    }

    private void checkCreditScore() {
        btnCheckScore.setEnabled(false);
        Toast.makeText(this, "Checking your credit score...", Toast.LENGTH_SHORT).show();

        new android.os.Handler().postDelayed(() -> {
            Random random = new Random();
            int creditScore = 600 + random.nextInt(250); // 600-850 range

            updateCreditScoreUI(creditScore);
            generateImprovementTips(creditScore);

            btnCheckScore.setEnabled(true);
        }, 2000);
    }

    private void updateCreditScoreUI(int score) {
        progressCreditScore.setProgress(score);
        tvCreditScore.setText(String.valueOf(score));

        if (score >= 800) {
            tvScoreCategory.setText("Excellent 🌟");
        } else if (score >= 740) {
            tvScoreCategory.setText("Very Good 👍");
        } else if (score >= 670) {
            tvScoreCategory.setText("Good ✅");
        } else if (score >= 580) {
            tvScoreCategory.setText("Fair ⚠️");
        } else {
            tvScoreCategory.setText("Poor ❌");
        }
    }

    private void generateImprovementTips(int score) {
        tipsContainer.removeAllViews();

        String[] tips;
        if (score >= 800) {
            tips = new String[]{
                    "Maintain current payment habits",
                    "Keep credit utilization below 30%",
                    "Avoid unnecessary credit inquiries"
            };
        } else if (score >= 670) {
            tips = new String[]{
                    "Pay bills on time consistently",
                    "Reduce credit card balances",
                    "Don't close old credit accounts"
            };
        } else {
            tips = new String[]{
                    "Set up payment reminders",
                    "Pay down high-interest debts first",
                    "Check credit report for errors"
            };
        }

        for (String tip : tips) {
            TextView tipView = new TextView(this);
            tipView.setText("💡 " + tip);
            tipView.setTextSize(14);
            tipView.setPadding(16, 12, 16, 12);
            tipView.setBackgroundResource(R.drawable.card_background);
            tipsContainer.addView(tipView);
        }
    }
}