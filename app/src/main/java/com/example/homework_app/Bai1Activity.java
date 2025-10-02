package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class Bai1Activity extends AppCompatActivity {
    private TextView tvContent;
    private Button btnShowNumbers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai1);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 1 - In số thỏa mãn");
        }

        // Initialize views
        tvContent = findViewById(R.id.tvContent);
        btnShowNumbers = findViewById(R.id.btnShowNumbers);

        // Set click listener for button
        btnShowNumbers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String result = printNumbers();
                tvContent.setText("Các số thỏa mãn yêu cầu là:\n" + result);
            }
        });
    }

    private String printNumbers() {
        StringBuilder result = new StringBuilder();

        for (int i = 10; i <= 200; i++) {
            if (i % 7 == 0 && i % 5 != 0) {
                if (result.length() > 0) {
                    result.append(", ");
                }
                result.append(i);
            }
        }

        return result.toString();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
