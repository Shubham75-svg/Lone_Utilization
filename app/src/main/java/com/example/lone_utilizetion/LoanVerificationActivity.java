package com.example.lone_utilizetion;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

public class LoanVerificationActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Toast.makeText(this, "SUCCESS! Loan Verification is working!", Toast.LENGTH_LONG).show();
        finish(); // Close immediately for testing
    }
}