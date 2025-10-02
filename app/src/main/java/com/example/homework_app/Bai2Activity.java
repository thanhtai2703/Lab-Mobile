package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai2Activity extends AppCompatActivity {
    private EditText etNumber;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai2);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 2 - Tính giai thừa");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        tvResult = findViewById(R.id.tvResult);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        // Set up button click listener
        btnCalculate.setOnClickListener(view -> calculateFactorial());
    }

    private void calculateFactorial() {
        String input = etNumber.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số N", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(input);

            if (n < 0) {
                Toast.makeText(this, "Vui lòng nhập số nguyên dương", Toast.LENGTH_SHORT).show();
                return;
            }

            if (n > 20) {
                Toast.makeText(this, "Số quá lớn (tối đa 20)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Using the Fractorial method from original Bai2 class
            int result = Fractorial(n);
            String resultText = String.format("Giai thua cua %d la: %d", n, result);
            tvResult.setText(resultText);
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Using the original method name and implementation from Bai2
    private int Fractorial(int n) {
        if (n <= 1) return 1;
        return n * Fractorial(n - 1);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
