package com.example.shareplate;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationActivity extends AppCompatActivity {

    EditText name, email, password, confirmPassword;
    Button registerButton;
    TextView loginText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        registerButton = findViewById(R.id.registerButton);
        loginText = findViewById(R.id.loginText);

        registerButton.setOnClickListener(v -> {

            String userName = name.getText().toString().trim();
            String userEmail = email.getText().toString().trim();
            String userPassword = password.getText().toString();
            String confirm = confirmPassword.getText().toString();

            if (userName.isEmpty() || userEmail.isEmpty()
                    || userPassword.isEmpty() || confirm.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(userEmail).matches()) {

                email.setError("Enter a valid email");

            } else if (userPassword.length() < 6) {

                password.setError("Password must be at least 6 characters");

            } else if (!userPassword.equals(confirm)) {

                confirmPassword.setError("Passwords do not match");

            } else {

                Toast.makeText(this,
                        "Registration successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        RegistrationActivity.this,
                        LoginActivity.class);

                startActivity(intent);
                finish();
            }
        });

        loginText.setOnClickListener(v -> {
            Intent intent = new Intent(
                    RegistrationActivity.this,
                    LoginActivity.class);

            startActivity(intent);
            finish();
        });
    }
}
