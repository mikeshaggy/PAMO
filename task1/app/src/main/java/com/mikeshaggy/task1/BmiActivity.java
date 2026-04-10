package com.mikeshaggy.task1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class BmiActivity extends AppCompatActivity {

    EditText etWeight;
    EditText etHeight;
    Button btnBackBmi;
    Button btnCalculateBmi;
    TextView tvBmiResult;
    TextView tvBmiInterpretation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        btnBackBmi = findViewById(R.id.btnBackBmi);
        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculateBmi = findViewById(R.id.btnCalculateBmi);
        tvBmiResult = findViewById(R.id.tvBmiResult);
        tvBmiInterpretation = findViewById(R.id.tvBmiInterpretation);

        btnBackBmi.setOnClickListener(v -> finish());
        btnCalculateBmi.setOnClickListener(v -> calculateBmi());
    }

    private void calculateBmi() {
        String weightStr = etWeight.getText().toString().trim();
        String heightStr = etHeight.getText().toString().trim();

        if (weightStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_fill_all_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        double weight;
        double heightCm;
        try {
            weight = Double.parseDouble(weightStr.replace(',', '.'));
            heightCm = Double.parseDouble(heightStr.replace(',', '.'));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, getString(R.string.toast_enter_valid_values), Toast.LENGTH_SHORT).show();
            return;
        }

        if (weight <= 0 || heightCm <= 0) {
            Toast.makeText(this, getString(R.string.toast_enter_valid_values), Toast.LENGTH_SHORT).show();
            return;
        }

        double heightM = heightCm / 100.0;
        double bmi = weight / (heightM * heightM);
        String bmiValue = String.format(Locale.US, "%.2f", bmi);

        tvBmiResult.setText(getString(R.string.bmi_result_format, bmiValue));
        tvBmiInterpretation.setText(getString(R.string.bmi_interpretation_format, getBmiInterpretation(bmi)));
    }

    private String getBmiInterpretation(double bmi) {
        if (bmi < 18.5) {
            return getString(R.string.bmi_underweight);
        } else if (bmi < 25) {
            return getString(R.string.bmi_normal);
        } else if (bmi < 30) {
            return getString(R.string.bmi_overweight);
        } else {
            return getString(R.string.bmi_obesity);
        }
    }
}
