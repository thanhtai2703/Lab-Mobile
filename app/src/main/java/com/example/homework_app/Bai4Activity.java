package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai4Activity extends AppCompatActivity {
    private EditText etNumber;
    private EditText etBase;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai4);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 4 - Chuyển đổi hệ cơ số");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        etBase = findViewById(R.id.etBase);
        tvResult = findViewById(R.id.tvResult);
        Button btnConvert = findViewById(R.id.btnConvert);

        // Set up button click listener
        btnConvert.setOnClickListener(view -> convertNumber());
    }

    private void convertNumber() {
        String numberInput = etNumber.getText().toString().trim();
        String baseInput = etBase.getText().toString().trim();

        if (numberInput.isEmpty() || baseInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int n = Integer.parseInt(numberInput);
            int b = Integer.parseInt(baseInput);

            if (n < 0) {
                Toast.makeText(this, "Vui lòng nhập số nguyên dương", Toast.LENGTH_SHORT).show();
                return;
            }

            if (b < 2 || b > 16) {
                Toast.makeText(this, "Cơ số phải từ 2 đến 16", Toast.LENGTH_SHORT).show();
                return;
            }

            // Perform the conversion
            String result = convert(n, b);

            // Display the result
            String formattedResult = "Số " + n + " trong hệ " + b + " là: " + result;
            tvResult.setText(formattedResult);
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    private String convert(int n, int b) {
        if (n == 0) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        int temp = n;

        while (temp > 0) {
            int r = temp % b;
            char c;
            if (r < 10) c = (char)(r + '0');
            else c = (char)(55 + r);
            temp = temp / b;
            result.insert(0, c);
        }

        return result.toString();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
