package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Arrays;

public class Bai13Activity extends AppCompatActivity {
    private EditText etArraySize;
    private LinearLayout layoutArrayElements;
    private EditText etArrayElements;
    private Button btnCreateArray;
    private Button btnProcess;
    private Button btnInsert;
    private TextView tvMaxResults;
    private TextView tvSortResults;
    private TextView tvInsertResult;
    private EditText etInsertNumber;

    private int[] array;
    private int[] sortedArray;
    private int arraySize;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai13);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 13 - Xử lý mảng");
        }

        // Initialize views
        etArraySize = findViewById(R.id.etArraySize);
        layoutArrayElements = findViewById(R.id.layoutArrayElements);
        etArrayElements = findViewById(R.id.etArrayElements);
        btnCreateArray = findViewById(R.id.btnCreateArray);
        btnProcess = findViewById(R.id.btnProcess);
        btnInsert = findViewById(R.id.btnInsert);
        tvMaxResults = findViewById(R.id.tvMaxResults);
        tvSortResults = findViewById(R.id.tvSortResults);
        tvInsertResult = findViewById(R.id.tvInsertResult);
        etInsertNumber = findViewById(R.id.etInsertNumber);

        // Set up button click listeners
        btnCreateArray.setOnClickListener(view -> showArrayInput());
        btnProcess.setOnClickListener(view -> processArray());
        btnInsert.setOnClickListener(view -> insertNumber());
    }

    private void showArrayInput() {
        String sizeInput = etArraySize.getText().toString().trim();

        if (sizeInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập kích thước mảng", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            arraySize = Integer.parseInt(sizeInput);

            if (arraySize <= 0) {
                Toast.makeText(this, "Kích thước mảng phải lớn hơn 0", Toast.LENGTH_SHORT).show();
                return;
            }

            if (arraySize > 100) {
                Toast.makeText(this, "Kích thước mảng quá lớn (tối đa 100)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Show the array elements input field
            layoutArrayElements.setVisibility(View.VISIBLE);

            // Clear the previous input if any
            etArrayElements.setText("");
            etArrayElements.setHint("Nhập " + arraySize + " số nguyên (VD: 5 2 8 1 9 3)");

            // Clear previous results
            tvMaxResults.setText("");
            tvSortResults.setText("");
            tvInsertResult.setText("");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    private void processArray() {
        String input = etArrayElements.getText().toString().trim();

        if (input.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập các phần tử mảng", Toast.LENGTH_SHORT).show();
            return;
        }

        // Split the input by spaces
        String[] elements = input.split("\\s+");

        // Check if the number of elements matches the specified array size
        if (elements.length != arraySize) {
            Toast.makeText(this, "Vui lòng nhập đúng " + arraySize + " phần tử", Toast.LENGTH_SHORT).show();
            return;
        }

        array = new int[arraySize];

        try {
            // Parse each element into an integer
            for (int i = 0; i < arraySize; i++) {
                array[i] = Integer.parseInt(elements[i]);
            }

            // Find max values
            findMax();

            // Sort the array
            sortArray();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Phần tử mảng phải là số nguyên", Toast.LENGTH_SHORT).show();
        }
    }

    private void findMax() {
        int n = array.length;
        int max1 = Integer.MIN_VALUE, max2 = Integer.MIN_VALUE;
        int idx1 = -1, idx2 = -1;

        for (int i = 0; i < n; i++) {
            if (array[i] > max1) {
                max2 = max1;
                idx2 = idx1;
                max1 = array[i];
                idx1 = i;
            } else if (array[i] > max2 && array[i] < max1) {
                max2 = array[i];
                idx2 = i;
            }
        }

        StringBuilder result = new StringBuilder();
        result.append("Số lớn nhất là ").append(max1).append(" tại vị trí ").append(idx1);
        if (idx2 != -1) {
            result.append("\nSố lớn thứ hai là ").append(max2).append(" tại vị trí ").append(idx2);
        } else {
            result.append("\nKhông có số lớn thứ hai");
        }

        tvMaxResults.setText(result.toString());
        tvMaxResults.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void sortArray() {
        sortedArray = Arrays.copyOf(array, array.length);
        quickSort(sortedArray, 0, sortedArray.length - 1);

        String result = "Mảng sau khi sắp xếp: " + Arrays.toString(sortedArray);
        tvSortResults.setText(result);
        tvSortResults.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void insertNumber() {
        if (sortedArray == null) {
            Toast.makeText(this, "Vui lòng xử lý mảng trước", Toast.LENGTH_SHORT).show();
            return;
        }

        String insertInput = etInsertNumber.getText().toString().trim();

        if (insertInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số cần chèn", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int x = Integer.parseInt(insertInput);
            int n = sortedArray.length;

            // Create new array with size n+1
            int[] newArray = new int[n + 1];
            int pos = n; // Default position at the end

            // Find the position to insert
            for (int i = 0; i < n; i++) {
                if (x < sortedArray[i]) {
                    pos = i;
                    break;
                }
            }

            // Copy elements and insert x at the correct position
            for (int i = 0; i < pos; i++) {
                newArray[i] = sortedArray[i];
            }
            newArray[pos] = x;
            for (int i = pos; i < n; i++) {
                newArray[i + 1] = sortedArray[i];
            }

            String result = "Mảng sau khi chèn " + x + ": " + Arrays.toString(newArray);
            tvInsertResult.setText(result);
            tvInsertResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    // QuickSort implementation from Bai13
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Helper method to convert dp to pixels
    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
