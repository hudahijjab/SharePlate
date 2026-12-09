package com.example.shareplate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    LinearLayout donateCard, findCard;
    LinearLayout reservationsCard, profileCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        donateCard = findViewById(R.id.donateCard);
        findCard = findViewById(R.id.findCard);
        reservationsCard = findViewById(R.id.reservationsCard);
        profileCard = findViewById(R.id.profileCard);

        donateCard.setOnClickListener(v ->
                Toast.makeText(this,
                        "Donate Food selected!",
                        Toast.LENGTH_SHORT).show());

        findCard.setOnClickListener(v ->
                Toast.makeText(this,
                        "Find Food selected!",
                        Toast.LENGTH_SHORT).show());

        reservationsCard.setOnClickListener(v ->
                Toast.makeText(this,
                        "My Reservations selected!",
                        Toast.LENGTH_SHORT).show());

        profileCard.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ProfileActivity.class
            );

            startActivity(intent);
        });
    }
}
