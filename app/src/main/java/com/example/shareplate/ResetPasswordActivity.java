package com.example.shareplate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText newPassword, confirmNewPassword;
    Button updatePasswordButton;
    TextView backToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        newPassword = findViewById(R.id.newPassword);
        confirmNewPassword = findViewById(R.id.confirmNewPassword);
        updatePasswordButton = findViewById(R.id.updatePasswordButton);
        backToLogin = findViewById(R.id.backToLogin);

        updatePasswordButton.setOnClickListener(v -> {

            String password = newPassword.getText().toString();
            String confirm = confirmNewPassword.getText().toString();

            if (password.isEmpty() || confirm.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            } else if (password.length() < 6) {

                newPassword.setError(
                        "Password must be at least 6 characters");

            } else if (!password.equals(confirm)) {

                confirmNewPassword.setError(
                        "Passwords do not match");

            } else {

                Toast.makeText(this,
                        "Password updated successfully!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        ResetPasswordActivity.this,
                        LoginActivity.class);

                intent.addFlags(
                        Intent.FLAG_ACTIVITY_CLEAR_TOP |
                                Intent.FLAG_ACTIVITY_SINGLE_TOP);

                startActivity(intent);
                finish();
            }
        });

        backToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ResetPasswordActivity.this,
                    LoginActivity.class);

            intent.addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(intent);
            finish();
        });
    }
}
