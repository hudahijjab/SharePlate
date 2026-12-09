package com.example.shareplate;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText recoveryEmail;
    Button recoveryButton;
    TextView backToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        recoveryEmail = findViewById(R.id.recoveryEmail);
        recoveryButton = findViewById(R.id.recoveryButton);
        backToLogin = findViewById(R.id.backToLogin);

        recoveryButton.setOnClickListener(v -> {

            String email = recoveryEmail.getText().toString().trim();

            if (email.isEmpty()) {
                recoveryEmail.setError("Please enter your email");

            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                recoveryEmail.setError("Enter a valid email");

            } else {

                Toast.makeText(this,
                        "Recovery instructions sent successfully!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ForgotPasswordActivity.this,
                        ResetPasswordActivity.class
                );

                startActivity(intent);
            }
        });

        backToLogin.setOnClickListener(v -> finish());
    }
}
