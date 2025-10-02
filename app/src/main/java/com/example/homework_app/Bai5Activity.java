package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai5Activity extends AppCompatActivity {
    private EditText etNumber;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai5);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 5 - Dãy Fibonacci");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        tvResult = findViewById(R.id.tvResult);
        Button btnGenerate = findViewById(R.id.btnGenerate);

        // Set up button click listener
        btnGenerate.setOnClickListener(view -> generateFibonacci());
    }

    private void generateFibonacci() {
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

            if (n > 100) {
                Toast.makeText(this, "Số quá lớn (tối đa 100)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Generate Fibonacci sequence
            StringBuilder resultBuilder = new StringBuilder();
            resultBuilder.append("Dãy Fibonacci " + n + " phần tử: ");

            int a = 0, b = 1;
            for (int i = 0; i < n; i++) {
                if (i == 0) {
                    resultBuilder.append(a);
                } else if (i == 1) {
                    resultBuilder.append(", ").append(b);
                } else {
                    int next = a + b;
                    resultBuilder.append(", ").append(next);
                    a = b;
                    b = next;
                }
            }

            tvResult.setText(resultBuilder.toString());
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
