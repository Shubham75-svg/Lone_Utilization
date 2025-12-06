package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

public class OtpVerificationActivity extends AppCompatActivity {

    private EditText etOtp;
    private Button btnVerifyOtp;
    private TextView tvOtpSentTo;

    private FirebaseAuth firebaseAuth;
    private String verificationId;
    private SharedPreferences sharedPreferences;

    private static final String TAG = "OtpVerification";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp_verification);

        firebaseAuth = FirebaseAuth.getInstance();
        sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        initializeViews();
        setupListeners();
    }

    private void initializeViews() {
        etOtp = findViewById(R.id.etOtp);
        btnVerifyOtp = findViewById(R.id.btnVerifyOtp);
        tvOtpSentTo = findViewById(R.id.tvOtpSentTo);

        verificationId = getIntent().getStringExtra("VERIFICATION_ID");
        String phoneNumber = getIntent().getStringExtra("MOBILE_NUMBER");

        if (phoneNumber != null)
            tvOtpSentTo.setText("OTP sent to: +91 " + phoneNumber);

        Log.d(TAG, "Verification ID: " + verificationId);
    }

    private void setupListeners() {

        btnVerifyOtp.setOnClickListener(v -> verifyOtp());

        // Auto submit when 6 digits entered
        etOtp.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(android.text.Editable s) {
                if (s.length() == 6) {
                    verifyOtp();
                }
            }
        });
    }

    private void verifyOtp() {

        String enteredOtp = etOtp.getText().toString().trim();

        if (enteredOtp.isEmpty() || enteredOtp.length() != 6) {
            etOtp.setError("Enter valid 6-digit OTP");
            etOtp.requestFocus();
            return;
        }

        btnVerifyOtp.setEnabled(false);
        btnVerifyOtp.setText("Verifying...");

        PhoneAuthCredential credential = PhoneAuthProvider.getCredential(verificationId, enteredOtp);

        firebaseAuth.signInWithCredential(credential).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Log.d(TAG, "OTP Verified Successfully");
                handleLoginSuccess();
            } else {
                Log.e(TAG, "OTP Verification Failed: " + task.getException());
                btnVerifyOtp.setEnabled(true);
                btnVerifyOtp.setText("Verify OTP");

                Toast.makeText(this, "Invalid OTP. Please try again.", Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void handleLoginSuccess() {
        saveUserSession();

        Toast.makeText(this, "Login Successful 🎉", Toast.LENGTH_SHORT).show();

        startActivity(new Intent(OtpVerificationActivity.this, DashboardActivity.class));
        finish();
    }

    private void saveUserSession() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("is_logged_in", true);
        editor.putString("phone_number", getIntent().getStringExtra("MOBILE_NUMBER"));
        editor.apply();
    }

    @Override
    public void onBackPressed() {
        finish(); // prevent login skip
    }
}
