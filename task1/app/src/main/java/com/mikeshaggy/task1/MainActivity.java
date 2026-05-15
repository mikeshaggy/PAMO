package com.mikeshaggy.task1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnBmi;
    Button btnCalories;
    Button btnBmiHistory;
    Button btnShopping;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        btnBmi = findViewById(R.id.btnBmi);
        btnCalories = findViewById(R.id.btnCalories);
        btnBmiHistory = findViewById(R.id.btnBmiHistory);
        btnShopping = findViewById(R.id.btnShopping);

        btnBmi.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BmiActivity.class)));

        btnCalories.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CaloriesActivity.class)));

        btnBmiHistory.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BmiHistoryActivity.class)));

        btnShopping.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ShoppingListActivity.class)));
    }
}
