package com.mikeshaggy.task1;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class BmiHistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi_history);

        Button btnBack = findViewById(R.id.btnBackHistory);
        btnBack.setOnClickListener(v -> finish());
    }
}
