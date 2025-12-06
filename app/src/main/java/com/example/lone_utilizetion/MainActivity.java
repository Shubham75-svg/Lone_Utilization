package com.example.lone_utilizetion;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthOptions;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private EditText etMobile;
    private Button btnRequestOtp, btnStateAgency, btnQuickLogin;
    private TextView tvMsg;
    private SharedPreferences sharedPreferences;

    private FirebaseAuth firebaseAuth;
    private String verificationId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        firebaseAuth = FirebaseAuth.getInstance();

        initializeViews();
        setupClickListeners();

        sharedPreferences = getSharedPreferences("LoanApp", MODE_PRIVATE);

        // Check if user is already logged in
        if (firebaseAuth.getCurrentUser() != null || isUserLoggedIn()) {
            navigateToDashboard();
        }
    }

    private void initializeViews() {
        etMobile = findViewById(R.id.etMobile);
        btnRequestOtp = findViewById(R.id.btnRequestOtp);
        btnStateAgency = findViewById(R.id.btnStateAgency);
        btnQuickLogin = findViewById(R.id.btnQuickLogin);
        tvMsg = findViewById(R.id.tvMsg);
    }

    private void setupClickListeners() {
        btnRequestOtp.setOnClickListener(v -> requestOtp());
        btnStateAgency.setOnClickListener(v -> showStateAgencyInfo());
        btnQuickLogin.setOnClickListener(v -> quickLogin());
    }

    private boolean isUserLoggedIn() {
        return sharedPreferences.getBoolean("is_logged_in", false);
    }

    private void requestOtp() {
        String mobileNumber = etMobile.getText().toString().trim();

        if (!validateMobileNumber(mobileNumber)) return;

        String phoneNumber = "+91" + mobileNumber;
        setButtonLoading(btnRequestOtp, "Sending OTP...");

        PhoneAuthOptions options = PhoneAuthOptions.newBuilder(firebaseAuth)
                .setPhoneNumber(phoneNumber)
                .setTimeout(60L, TimeUnit.SECONDS)
                .setActivity(MainActivity.this)
                .setCallbacks(new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {

                    @Override
                    public void onVerificationCompleted(@NonNull PhoneAuthCredential credential) {
                        // Auto verify
                        firebaseAuth.signInWithCredential(credential)
                                .addOnCompleteListener(task -> {
                                    if (task.isSuccessful()) {
                                        saveLoginState();
                                        navigateToDashboard();
                                    }
                                });
                    }

                    @Override
                    public void onVerificationFailed(@NonNull FirebaseException e) {
                        showMessage("Failed: " + e.getMessage(), false);
                        setButtonNormal(btnRequestOtp, "Request OTP");
                    }

                    @Override
                    public void onCodeSent(@NonNull String id, @NonNull PhoneAuthProvider.ForceResendingToken token) {
                        verificationId = id;

                        setButtonNormal(btnRequestOtp, "Request OTP");
                        showMessage("OTP sent to " + phoneNumber, true);

                        Intent intent = new Intent(MainActivity.this, OtpVerificationActivity.class);
                        intent.putExtra("VERIFICATION_ID", verificationId);
                        intent.putExtra("MOBILE_NUMBER", mobileNumber);
                        startActivity(intent);
                    }
                }).build();

        PhoneAuthProvider.verifyPhoneNumber(options);
    }

    private boolean validateMobileNumber(String mobileNumber) {
        if (TextUtils.isEmpty(mobileNumber)) {
            etMobile.setError("Please enter mobile number");
            etMobile.requestFocus();
            return false;
        }

        if (mobileNumber.length() != 10) {
            etMobile.setError("Enter valid 10-digit number");
            etMobile.requestFocus();
            return false;
        }

        return true;
    }

    private void saveLoginState() {
        sharedPreferences.edit().putBoolean("is_logged_in", true).apply();
    }

    private void showStateAgencyInfo() {
        Toast.makeText(this,
                "🏛 Government Loan Portal Features:\n• Subsidy Info\n• Schemes\n• Application Tracking",
                Toast.LENGTH_LONG).show();
    }

    private void quickLogin() {
        etMobile.setText("9876543210");
        showMessage("Quick login enabled", true);

        new android.os.Handler().postDelayed(this::requestOtp, 600);
    }

    private void setButtonLoading(Button button, String text) {
        button.setEnabled(false);
        button.setText(text);
    }

    private void setButtonNormal(Button button, String text) {
        button.setEnabled(true);
        button.setText(text);
    }

    private void showMessage(String message, boolean success) {
        tvMsg.setText(message);
        tvMsg.setTextColor(getResources().getColor(success ?
                android.R.color.holo_green_dark : android.R.color.holo_red_dark));
    }

    private void navigateToDashboard() {
        startActivity(new Intent(MainActivity.this, DashboardActivity.class));
        finish();
    }

    @Override
    public void onBackPressed() {
        finishAffinity();
    }
}
