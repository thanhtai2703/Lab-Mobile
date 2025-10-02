package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai12Activity extends AppCompatActivity {
    private EditText etString1;
    private EditText etString2;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai12);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 12 - Kiểm tra chuỗi con");
        }

        // Initialize views
        etString1 = findViewById(R.id.etString1);
        etString2 = findViewById(R.id.etString2);
        tvResult = findViewById(R.id.tvResult);
        Button btnCheck = findViewById(R.id.btnCheck);

        // Set up button click listener
        btnCheck.setOnClickListener(view -> checkContainment());
    }

    private void checkContainment() {
        String s1 = etString1.getText().toString().trim();
        String s2 = etString2.getText().toString().trim();

        if (s1.isEmpty() || s2.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ cả hai chuỗi", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check if s1 contains s2 using the original method logic from Bai12
        if (s1.contains(s2)) {
            tvResult.setText("\"" + s1 + "\" chứa \"" + s2 + "\"");
        } else {
            tvResult.setText("\"" + s1 + "\" không chứa \"" + s2 + "\"");
        }
        tvResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
