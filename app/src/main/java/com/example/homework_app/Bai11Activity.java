package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.Map;

public class Bai11Activity extends AppCompatActivity {
    private EditText etInputString;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai11);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 11 - Tần suất ký tự");
        }

        // Initialize views
        etInputString = findViewById(R.id.etInputString);
        tvResult = findViewById(R.id.tvResult);
        Button btnAnalyze = findViewById(R.id.btnAnalyze);

        // Set up button click listener
        btnAnalyze.setOnClickListener(view -> analyzeCharFrequency());
    }

    private void analyzeCharFrequency() {
        String input = etInputString.getText().toString();

        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập chuỗi văn bản", Toast.LENGTH_SHORT).show();
            return;
        }

        // Get the character frequency map
        Map<Character, Integer> frequencyMap = CountChar(input);

        // Build a formatted result string
        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("Tần suất xuất hiện của các ký tự:\n\n");

        for (Map.Entry<Character, Integer> entry : frequencyMap.entrySet()) {
            String charDisplay = entry.getKey() == ' ' ? "Khoảng trắng" : "'" + entry.getKey() + "'";
            resultBuilder.append(charDisplay).append(": ").append(entry.getValue()).append("\n");
        }

        // Display the result
        tvResult.setText(resultBuilder.toString());
        tvResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    // Using the original method from Bai11 class
    private Map<Character, Integer> CountChar(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) + 1);
            } else {
                map.put(ch, 1);
            }
        }
        return map;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
