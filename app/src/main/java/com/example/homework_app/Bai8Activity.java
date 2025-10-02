package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ProgressBar;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Bai8Activity extends AppCompatActivity {
    private TextView tvResult;
    private TextView tvLoading;
    private ProgressBar progressBar;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai8);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 8 - Số nguyên tố 5 chữ số");
        }

        // Initialize views
        tvResult = findViewById(R.id.tvResult);
        tvLoading = findViewById(R.id.tvLoading);
        progressBar = findViewById(R.id.progressBar);

        // Set up the progress bar
        progressBar.setMax(90000); // 100000 - 10000
        progressBar.setProgress(0);

        // Find 5-digit prime numbers in background
        findPrimes();
    }

    private void findPrimes() {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.execute(() -> {
            List<Integer> primeNumbers = new ArrayList<>();
            int counter = 0;

            for (int i = 10000; i < 100000; i++) {
                if (Check_Element(i)) {
                    primeNumbers.add(i);
                }

                // Update progress every 100 numbers
                if (++counter % 100 == 0) {
                    int progress = i - 10000;
                    updateProgress(progress, primeNumbers.size());
                }
            }

            // Format and display results
            final StringBuilder resultBuilder = new StringBuilder();
            resultBuilder.append("Các số nguyên tố có 5 chữ số là:\n\n");

            int count = 0;
            for (Integer prime : primeNumbers) {
                resultBuilder.append(prime);
                count++;

                // Add formatting: 5 numbers per row for better readability
                if (count % 5 == 0) {
                    resultBuilder.append("\n");
                } else {
                    resultBuilder.append(", ");
                }
            }

            // Remove trailing comma if needed
            if (resultBuilder.charAt(resultBuilder.length() - 2) == ',') {
                resultBuilder.setLength(resultBuilder.length() - 2);
            }

            // Add total count
            resultBuilder.append("\n\nTổng cộng: ").append(primeNumbers.size()).append(" số");

            // Update UI on main thread
            mainHandler.post(() -> {
                tvLoading.setText("Hoàn thành!");
                tvResult.setText(resultBuilder.toString());
                tvResult.setTextColor(getResources().getColor(android.R.color.black));
                progressBar.setProgress(progressBar.getMax());
            });
        });
    }

    private void updateProgress(int progress, int foundCount) {
        mainHandler.post(() -> {
            progressBar.setProgress(progress);
            tvLoading.setText("Đang tìm... Đã tìm thấy: " + foundCount);
        });
    }

    // Using the original method from Bai8
    private boolean Check_Element(int x) {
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
