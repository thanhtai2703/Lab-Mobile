package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class Bai15Activity extends AppCompatActivity {
    private EditText etCode1, etCode2, etCode3, etCode4, etCode5;
    private Button btnValidate;
    private TextView tvResult;
    private final String regex = "^00[2-5]L[0-9]{4}$";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai15);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 15 - Kiểm tra mã hợp lệ");
        }

        // Initialize views
        etCode1 = findViewById(R.id.etCode1);
        etCode2 = findViewById(R.id.etCode2);
        etCode3 = findViewById(R.id.etCode3);
        etCode4 = findViewById(R.id.etCode4);
        etCode5 = findViewById(R.id.etCode5);
        btnValidate = findViewById(R.id.btnValidate);
        tvResult = findViewById(R.id.tvResult);

        // Add text change listeners to each EditText for real-time validation
        setupTextChangeListener(etCode1);
        setupTextChangeListener(etCode2);
        setupTextChangeListener(etCode3);
        setupTextChangeListener(etCode4);
        setupTextChangeListener(etCode5);

        // Set up button click listener for final validation
        btnValidate.setOnClickListener(view -> validateAllCodes());
    }

    private void setupTextChangeListener(final EditText editText) {
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Not used
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Not used
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Check if the text has reached 8 characters (the length of a valid code)
                if (s.length() == 8) {
                    validateSingleCode(editText);
                }
            }
        });
    }

    private void validateSingleCode(EditText editText) {
        String code = editText.getText().toString().trim();

        if (!code.matches(regex)) {
            // Code is invalid - show error message and reset the field
            tvResult.setText("Mã không hợp lệ: " + code);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));

            // Reset the field after a short delay so user can see what they typed
            editText.postDelayed(() -> {
                editText.setText("");
                editText.requestFocus();
            }, 1000); // 1 second delay before resetting
        } else {
            // Code is valid - show success message
            tvResult.setText("Mã hợp lệ: " + code);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        }
    }

    private void validateAllCodes() {
        // Get all codes
        String code1 = etCode1.getText().toString().trim();
        String code2 = etCode2.getText().toString().trim();
        String code3 = etCode3.getText().toString().trim();
        String code4 = etCode4.getText().toString().trim();
        String code5 = etCode5.getText().toString().trim();

        // Check if all fields are filled
        if (code1.isEmpty() || code2.isEmpty() || code3.isEmpty() || code4.isEmpty() || code5.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đủ 5 mã", Toast.LENGTH_SHORT).show();
            return;
        }

        // Check each code against regex
        boolean allValid = true;
        StringBuilder invalidCodes = new StringBuilder();

        if (!code1.matches(regex)) {
            allValid = false;
            invalidCodes.append("Mã 1, ");
            etCode1.setText("");
        }
        if (!code2.matches(regex)) {
            allValid = false;
            invalidCodes.append("Mã 2, ");
            etCode2.setText("");
        }
        if (!code3.matches(regex)) {
            allValid = false;
            invalidCodes.append("Mã 3, ");
            etCode3.setText("");
        }
        if (!code4.matches(regex)) {
            allValid = false;
            invalidCodes.append("Mã 4, ");
            etCode4.setText("");
        }
        if (!code5.matches(regex)) {
            allValid = false;
            invalidCodes.append("Mã 5, ");
            etCode5.setText("");
        }

        // Display result
        if (allValid) {
            tvResult.setText("Tất cả các mã đều hợp lệ!");
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else {
            // Remove trailing comma and space
            if (invalidCodes.length() > 2) {
                invalidCodes.setLength(invalidCodes.length() - 2);
            }
            tvResult.setText("Các mã không hợp lệ: " + invalidCodes);
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
