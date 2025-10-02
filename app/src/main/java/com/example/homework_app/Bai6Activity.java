package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai6Activity extends AppCompatActivity {
    private EditText etNumberA;
    private EditText etNumberB;
    private TextView tvResultGCD;
    private TextView tvResultLCM;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai6);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 6 - ƯCLN và BCNN");
        }

        // Initialize views
        etNumberA = findViewById(R.id.etNumberA);
        etNumberB = findViewById(R.id.etNumberB);
        tvResultGCD = findViewById(R.id.tvResultGCD);
        tvResultLCM = findViewById(R.id.tvResultLCM);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        // Set up button click listener
        btnCalculate.setOnClickListener(view -> calculateResults());
    }

    private void calculateResults() {
        String inputA = etNumberA.getText().toString().trim();
        String inputB = etNumberB.getText().toString().trim();

        if (inputA.isEmpty() || inputB.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ số a và b", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int a = Integer.parseInt(inputA);
            int b = Integer.parseInt(inputB);

            if (a <= 0 || b <= 0) {
                Toast.makeText(this, "Vui lòng nhập số nguyên dương", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculate GCD and LCM
            int gcdResult = gcd(a, b);
            int lcmResult = lcm(a, b);

            // Display results
            tvResultGCD.setText("ƯCLN: " + gcdResult);
            tvResultLCM.setText("BCNN: " + lcmResult);

            // Set text color to black for better visibility
            tvResultGCD.setTextColor(getResources().getColor(android.R.color.black));
            tvResultLCM.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Using the original method from Bai6
    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    // Using the original method from Bai6
    private int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
