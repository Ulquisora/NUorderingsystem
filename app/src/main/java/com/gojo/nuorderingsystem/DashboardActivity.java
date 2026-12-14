package com.gojo.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView txtWelcome, txtOrder;
    RadioGroup radioGroupFood;
    Button btnOrder, btnShare;

    String selectedFood = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        txtWelcome = findViewById(R.id.txtWelcome);
        txtOrder = findViewById(R.id.txtOrder);
        radioGroupFood = findViewById(R.id.radioGroupFood);
        btnOrder = findViewById(R.id.btnOrder);
        btnShare = findViewById(R.id.btnShare);

        String username = getIntent().getStringExtra("username");

        if (username != null) {
            txtWelcome.setText("Welcome, " + username + "!");
        } else {
            txtWelcome.setText("Welcome!");
        }

        btnOrder.setOnClickListener(v -> {

            int selectedId = radioGroupFood.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(
                        DashboardActivity.this,
                        "Please select a food!",
                        Toast.LENGTH_SHORT
                ).show();
            } else {

                RadioButton selectedRadioButton =
                        findViewById(selectedId);

                selectedFood = selectedRadioButton.getText().toString();

                txtOrder.setText("Your Order: " + selectedFood);

                Toast.makeText(
                        DashboardActivity.this,
                        "Order Confirmed!",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        radioGroupFood.setOnCheckedChangeListener(
                (group, checkedId) -> {
                    selectedFood = "";
                    txtOrder.setText("");
                }
        );

        btnShare.setOnClickListener(v -> {

            if (selectedFood.isEmpty()) {

                Toast.makeText(
                        DashboardActivity.this,
                        "Please confirm your order first!",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Intent shareIntent = new Intent(Intent.ACTION_SEND);

                shareIntent.setType("text/plain");

                shareIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        "My order from NU Ordering System: " + selectedFood
                );

                startActivity(
                        Intent.createChooser(
                                shareIntent,
                                "Share Your Order"
                        )
                );
            }
        });
    }
}