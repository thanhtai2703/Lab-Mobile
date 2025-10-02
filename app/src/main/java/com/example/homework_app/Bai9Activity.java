package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai9Activity extends AppCompatActivity {
    private EditText etNumber;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai9);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 9 - Phân tích thừa số nguyên tố");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        tvResult = findViewById(R.id.tvResult);
        Button btnFactorize = findViewById(R.id.btnFactorize);

        // Set up button click listener
        btnFactorize.setOnClickListener(view -> factorizeNumber());
    }

    private void factorizeNumber() {
        String input = etNumber.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số N", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(input);

            if (n < 1) {
                Toast.makeText(this, "Vui lòng nhập số nguyên dương", Toast.LENGTH_SHORT).show();
                return;
            }

            // Calculate prime factorization
            StringBuilder resultBuilder = new StringBuilder();
            resultBuilder.append("Phân tích thừa số nguyên tố của ").append(n).append(" là: ");

            // Use the original Calculate method logic, but append to StringBuilder
            // instead of printing to console
            calculateToPrettyString(n, resultBuilder);

            tvResult.setText(resultBuilder.toString());
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Adapted from the original Calculate method in Bai9 class
    private void calculateToPrettyString(int n, StringBuilder result) {
        int originalN = n;

        // Handle special cases
        if (n == 1) {
            result.append("1");
            return;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            while (n % i == 0) {
                result.append(i);
                n /= i;
                if (n != 1) result.append(" * ");
            }
        }

        if (n > 1) {
            result.append(n);
        }

        // If no factorization was found (prime number)
        if (originalN == n) {
            result.append(n).append(" (số nguyên tố)");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
