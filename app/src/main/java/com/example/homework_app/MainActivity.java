package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Hide the action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Set up click listener for Bai1 button
        Button btnBaiTap1 = findViewById(R.id.btnBaiTap1);
        btnBaiTap1.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai1Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai2 button
        Button btnBaiTap2 = findViewById(R.id.btnBaiTap2);
        btnBaiTap2.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai2Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai3 button
        Button btnBaiTap3 = findViewById(R.id.btnBaiTap3);
        btnBaiTap3.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai3Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai4 button
        Button btnBaiTap4 = findViewById(R.id.btnBaiTap4);
        btnBaiTap4.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai4Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai5 button
        Button btnBaiTap5 = findViewById(R.id.btnBaiTap5);
        btnBaiTap5.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai5Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai6 button
        Button btnBaiTap6 = findViewById(R.id.btnBaiTap6);
        btnBaiTap6.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai6Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai7 button
        Button btnBaiTap7 = findViewById(R.id.btnBaiTap7);
        btnBaiTap7.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai7Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai8 button
        Button btnBaiTap8 = findViewById(R.id.btnBaiTap8);
        btnBaiTap8.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai8Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai9 button
        Button btnBaiTap9 = findViewById(R.id.btnBaiTap9);
        btnBaiTap9.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai9Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai10 button
        Button btnBaiTap10 = findViewById(R.id.btnBaiTap10);
        btnBaiTap10.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai10Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai11 button
        Button btnBaiTap11 = findViewById(R.id.btnBaiTap11);
        btnBaiTap11.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai11Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai12 button
        Button btnBaiTap12 = findViewById(R.id.btnBaiTap12);
        btnBaiTap12.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai12Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai13 button
        Button btnBaiTap13 = findViewById(R.id.btnBaiTap13);
        btnBaiTap13.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai13Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai14 button
        Button btnBaiTap14 = findViewById(R.id.btnBaiTap14);
        btnBaiTap14.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai14Activity.class);
            startActivity(intent);
        });

        // Set up click listener for Bai15 button
        Button btnBaiTap15 = findViewById(R.id.btnBaiTap15);
        btnBaiTap15.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Bai15Activity.class);
            startActivity(intent);
        });
    }
}
