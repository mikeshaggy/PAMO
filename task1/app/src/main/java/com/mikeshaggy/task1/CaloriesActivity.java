package com.mikeshaggy.task1;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class CaloriesActivity extends AppCompatActivity {
    RadioGroup rgGender;
    RadioButton rbMale, rbFemale;
    EditText etAge, etWeightCalories, etHeightCalories;
    Spinner spinnerActivity;
    Button btnBackCalories;
    Button btnCalculateCalories;
    TextView tvCaloriesResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calories);

        btnBackCalories = findViewById(R.id.btnBackCalories);
        rgGender = findViewById(R.id.rgGender);
        rbMale = findViewById(R.id.rbMale);
        rbFemale = findViewById(R.id.rbFemale);
        etAge = findViewById(R.id.etAge);
        etWeightCalories = findViewById(R.id.etWeightCalories);
        etHeightCalories = findViewById(R.id.etHeightCalories);
        spinnerActivity = findViewById(R.id.spinnerActivity);
        btnCalculateCalories = findViewById(R.id.btnCalculateCalories);
        tvCaloriesResult = findViewById(R.id.tvCaloriesResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
            getResources().getStringArray(R.array.activity_levels)
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerActivity.setAdapter(adapter);

        btnBackCalories.setOnClickListener(v -> finish());
        btnCalculateCalories.setOnClickListener(v -> calculateCalories());
    }

    private void calculateCalories() {
        String ageStr = etAge.getText().toString().trim();
        String weightStr = etWeightCalories.getText().toString().trim();
        String heightStr = etHeightCalories.getText().toString().trim();

        if (rgGender.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, getString(R.string.toast_select_gender), Toast.LENGTH_SHORT).show();
            return;
        }

        if (ageStr.isEmpty() || weightStr.isEmpty() || heightStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_fill_all_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        int age;
        double weight;
        double height;
        try {
            age = Integer.parseInt(ageStr);
            weight = Double.parseDouble(weightStr.replace(',', '.'));
            height = Double.parseDouble(heightStr.replace(',', '.'));
        } catch (NumberFormatException ex) {
            Toast.makeText(this, getString(R.string.toast_enter_valid_values), Toast.LENGTH_SHORT).show();
            return;
        }

        if (age <= 0 || weight <= 0 || height <= 0) {
            Toast.makeText(this, getString(R.string.toast_enter_valid_values), Toast.LENGTH_SHORT).show();
            return;
        }

        double bmr;

        if (rbMale.isChecked()) {
            bmr = 66.47 + (13.75 * weight) + (5.003 * height) - (6.755 * age);
        } else {
            bmr = 655.1 + (9.563 * weight) + (1.850 * height) - (4.676 * age);
        }

        double activityFactor = getActivityFactor(spinnerActivity.getSelectedItemPosition());
        double calories = bmr * activityFactor;
        String caloriesValue = String.format(Locale.US, "%.2f", calories);

        tvCaloriesResult.setText(getString(R.string.calories_result_format, caloriesValue));
    }

    private double getActivityFactor(int position) {
        switch (position) {
            case 0:
                return 1.2;
            case 1:
                return 1.375;
            case 2:
                return 1.55;
            case 3:
                return 1.725;
            case 4:
                return 1.9;
            default:
                return 1.2;
        }
    }
}
