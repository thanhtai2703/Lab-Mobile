package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai7Activity extends AppCompatActivity {
    private EditText etNumber;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai7);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 7 - Số nguyên tố");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        tvResult = findViewById(R.id.tvResult);
        Button btnFind = findViewById(R.id.btnFind);

        // Set up button click listener
        btnFind.setOnClickListener(view -> findPrimes());
    }

    private void findPrimes() {
        String input = etNumber.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số N", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(input);

            if (n < 2) {
                Toast.makeText(this, "Vui lòng nhập số nguyên từ 2 trở lên", Toast.LENGTH_SHORT).show();
                return;
            }

            if (n > 10000) {
                Toast.makeText(this, "Số quá lớn (tối đa 10000)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Find prime numbers less than n
            StringBuilder resultBuilder = new StringBuilder();
            resultBuilder.append("Các số nguyên tố nhỏ hơn ").append(n).append(" là:\n\n");

            for (int i = 2; i < n; i++) {
                if (checkPrime(i)) {
                    resultBuilder.append(i).append(", ");
                }
            }

            // Remove the trailing comma and space if there are prime numbers
            if (resultBuilder.length() > 0 && resultBuilder.charAt(resultBuilder.length() - 2) == ',') {
                resultBuilder.setLength(resultBuilder.length() - 2);
            }

            tvResult.setText(resultBuilder.toString());
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Using the original method from Bai7
    private boolean checkPrime(int x) {
        if (x == 1 || x == 0) return false;
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
