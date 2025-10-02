package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai10Activity extends AppCompatActivity {
    private EditText etInputString;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai10);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 10 - Đếm số từ");
        }

        // Initialize views
        etInputString = findViewById(R.id.etInputString);
        tvResult = findViewById(R.id.tvResult);
        Button btnCount = findViewById(R.id.btnCount);

        // Set up button click listener
        btnCount.setOnClickListener(view -> countWords());
    }

    private void countWords() {
        String input = etInputString.getText().toString();

        if (input.trim().isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập chuỗi văn bản", Toast.LENGTH_SHORT).show();
            return;
        }

        // Count words using the algorithm from Bai10 class
        int wordCount = CountWord(input);

        // Display the result
        String result = "Số từ trong chuỗi: " + wordCount;
        tvResult.setText(result);
        tvResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    // Using the original method from Bai10 class
    private int CountWord(String s) {
        int count = 0;
        boolean beginword = false;
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(!Character.isWhitespace(ch)){
                if(!beginword){
                    count++;
                    beginword = true;
                }
            }
            else beginword = false;
        }
        return count;
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
