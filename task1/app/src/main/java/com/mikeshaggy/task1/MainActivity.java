package com.mikeshaggy.task1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnBmi;
    Button btnCalories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        btnBmi = findViewById(R.id.btnBmi);
        btnCalories = findViewById(R.id.btnCalories);

        btnBmi.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, BmiActivity.class)));

        btnCalories.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, CaloriesActivity.class)));
    }
}
