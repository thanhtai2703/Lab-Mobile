package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.util.LinkedHashMap;
import java.util.Map;

public class Bai3Activity extends AppCompatActivity {
    private EditText etNumber;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai3);

        // Set up back button in action bar with a simple title
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài tập 3");
        }

        // Initialize views
        etNumber = findViewById(R.id.etNumber);
        tvResult = findViewById(R.id.tvResult);
        Button btnGenerate = findViewById(R.id.btnGenerate);

        // Set up button click listener
        btnGenerate.setOnClickListener(view -> generateSquares());
    }

    private void generateSquares() {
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

            if (n > 1000) {
                Toast.makeText(this, "Số quá lớn (tối đa 1000)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Using the MyMap method from original Bai3 class
            Map<Integer, Integer> map = MyMap(n);

            // Format the result
            StringBuilder resultBuilder = new StringBuilder();
            resultBuilder.append("Day so theo yeu cau la:\n");

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                resultBuilder.append(entry.getKey()).append(":").append(entry.getValue()).append(", ");
            }

            // Remove the trailing comma and space
            if (resultBuilder.length() > 2) {
                resultBuilder.setLength(resultBuilder.length() - 2);
            }

            tvResult.setText(resultBuilder.toString());
            tvResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // Using the original method from Bai3
    private Map<Integer, Integer> MyMap(int n) {
        Map<Integer, Integer> map = new LinkedHashMap<>();
        for (int i = 1; i <= n; i++) {
            map.put(i, i * i);
        }
        return map;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
