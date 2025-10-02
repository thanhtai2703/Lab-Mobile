package com.example.homework_app;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

public class Bai14Activity extends AppCompatActivity {
    private EditText etRows;
    private EditText etColumns;
    private LinearLayout layoutMatrixInput;
    private TableLayout matrixInputContainer;
    private TextView tvMatrixResult;
    private Button btnCreateMatrix;
    private Button btnFindMax;
    private Button btnScanPrimes;
    private Button btnSortColumns;
    private Button btnCheckColumns;

    private int[][] matrix;
    private int n; // rows
    private int m; // columns
    private EditText[][] matrixInputFields;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bai14);

        // Set up back button in action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Bài 14 - Xử lý ma trận");
        }

        // Initialize views
        etRows = findViewById(R.id.etRows);
        etColumns = findViewById(R.id.etColumns);
        layoutMatrixInput = findViewById(R.id.layoutMatrixInput);
        matrixInputContainer = findViewById(R.id.matrixInputContainer);
        tvMatrixResult = findViewById(R.id.tvMatrixResult);
        btnCreateMatrix = findViewById(R.id.btnCreateMatrix);
        btnFindMax = findViewById(R.id.btnFindMax);
        btnScanPrimes = findViewById(R.id.btnScanPrimes);
        btnSortColumns = findViewById(R.id.btnSortColumns);
        btnCheckColumns = findViewById(R.id.btnCheckColumns);

        // Set up button click listeners
        btnCreateMatrix.setOnClickListener(view -> createMatrixInputs());
        btnFindMax.setOnClickListener(view -> findMax());
        btnScanPrimes.setOnClickListener(view -> scanPrimeElements());
        btnSortColumns.setOnClickListener(view -> sortColumns());
        btnCheckColumns.setOnClickListener(view -> checkColumnElements());
    }

    private void createMatrixInputs() {
        String rowsInput = etRows.getText().toString().trim();
        String columnsInput = etColumns.getText().toString().trim();

        if (rowsInput.isEmpty() || columnsInput.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập kích thước ma trận", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            n = Integer.parseInt(rowsInput);
            m = Integer.parseInt(columnsInput);

            if (n <= 0 || m <= 0) {
                Toast.makeText(this, "Kích thước ma trận phải lớn hơn 0", Toast.LENGTH_SHORT).show();
                return;
            }

            if (n > 10 || m > 10) {
                Toast.makeText(this, "Kích thước ma trận quá lớn (tối đa 10x10)", Toast.LENGTH_SHORT).show();
                return;
            }

            // Clear previous inputs
            matrixInputContainer.removeAllViews();
            matrixInputFields = new EditText[n][m];

            // Create input fields for matrix elements in a table layout with better styling
            for (int i = 0; i < n; i++) {
                TableRow row = new TableRow(this);
                row.setLayoutParams(new TableLayout.LayoutParams(
                        TableLayout.LayoutParams.MATCH_PARENT,
                        TableLayout.LayoutParams.WRAP_CONTENT));

                for (int j = 0; j < m; j++) {
                    EditText etElement = new EditText(this);
                    etElement.setHint("0");
                    etElement.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_SIGNED);
                    etElement.setTextSize(16);
                    etElement.setGravity(Gravity.CENTER);
                    etElement.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));

                    // Create a clear white background with border for better visibility
                    GradientDrawable shape = new GradientDrawable();
                    shape.setCornerRadius(8);
                    shape.setColor(Color.WHITE);
                    shape.setStroke(2, Color.GRAY);
                    etElement.setBackground(shape);

                    TableRow.LayoutParams params = new TableRow.LayoutParams(
                            TableRow.LayoutParams.WRAP_CONTENT,
                            TableRow.LayoutParams.WRAP_CONTENT);
                    params.setMargins(dpToPx(4), dpToPx(4), dpToPx(4), dpToPx(4));
                    params.width = dpToPx(50); // Fixed width for uniform appearance
                    params.height = dpToPx(50); // Fixed height for square cells
                    etElement.setLayoutParams(params);

                    matrixInputFields[i][j] = etElement;
                    row.addView(etElement);
                }

                matrixInputContainer.addView(row);
            }

            // Show the matrix input layout and operation buttons
            layoutMatrixInput.setVisibility(View.VISIBLE);

            // Display a help message
            tvMatrixResult.setText("Vui lòng nhập các phần tử của ma trận " + n + "x" + m + " vào các ô trên.");
            tvMatrixResult.setTextColor(getResources().getColor(android.R.color.black));

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Vui lòng nhập số hợp lệ", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean readMatrixValues() {
        matrix = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                String elementValue = matrixInputFields[i][j].getText().toString().trim();

                if (elementValue.isEmpty()) {
                    Toast.makeText(this, "Vui lòng nhập đầy đủ các phần tử ma trận", Toast.LENGTH_SHORT).show();
                    return false;
                }

                try {
                    matrix[i][j] = Integer.parseInt(elementValue);
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Phần tử ma trận phải là số nguyên", Toast.LENGTH_SHORT).show();
                    return false;
                }
            }
        }

        return true;
    }

    private void findMax() {
        if (!readMatrixValues()) {
            return;
        }

        int max = matrix[0][0];
        int row = 0, col = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                    row = i;
                    col = j;
                }
            }
        }

        String result = "Phần tử lớn nhất: " + max + " tại vị trí: (" + row + "," + col + ")";
        tvMatrixResult.setText(result);
        tvMatrixResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void scanPrimeElements() {
        if (!readMatrixValues()) {
            return;
        }

        // Create a copy of the matrix for visualization
        int[][] resultMatrix = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (checkPrime(matrix[i][j])) {
                    resultMatrix[i][j] = matrix[i][j];
                } else {
                    resultMatrix[i][j] = 0;
                }
            }
        }

        // Format and display the result
        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("Ma trận sau khi duyệt số nguyên tố:\n\n");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                resultBuilder.append(String.format("%4d ", resultMatrix[i][j]));
            }
            resultBuilder.append("\n");
        }

        tvMatrixResult.setText(resultBuilder.toString());
        tvMatrixResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void sortColumns() {
        if (!readMatrixValues()) {
            return;
        }

        // Create a copy of the matrix for sorting
        int[][] sortedMatrix = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sortedMatrix[i][j] = matrix[i][j];
            }
        }

        // Sort each column
        for (int j = 0; j < m; j++) {
            int[] column = new int[n];

            // Extract column values
            for (int i = 0; i < n; i++) {
                column[i] = sortedMatrix[i][j];
            }

            // Sort column
            sort(column);

            // Put sorted values back into the matrix
            for (int i = 0; i < n; i++) {
                sortedMatrix[i][j] = column[i];
            }
        }

        // Format and display the result
        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("Ma trận sau khi sắp xếp từng cột:\n\n");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                resultBuilder.append(String.format("%4d ", sortedMatrix[i][j]));
            }
            resultBuilder.append("\n");
        }

        tvMatrixResult.setText(resultBuilder.toString());
        tvMatrixResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    private void checkColumnElements() {
        if (!readMatrixValues()) {
            return;
        }

        int[] count = new int[m];

        // Count prime numbers in each column
        for (int j = 0; j < m; j++) {
            count[j] = 0;
            for (int i = 0; i < n; i++) {
                if (checkPrime(matrix[i][j])) {
                    count[j]++;
                }
            }
        }

        // Find the column with the most prime numbers
        int max = count[0];
        int maxIndex = 0;

        for (int j = 1; j < m; j++) {
            if (count[j] > max) {
                max = count[j];
                maxIndex = j;
            }
        }

        StringBuilder resultBuilder = new StringBuilder();
        resultBuilder.append("Cột có nhiều số nguyên tố nhất: ").append(maxIndex).append("\n\n");
        resultBuilder.append("Số lượng số nguyên tố trên từng cột:\n");

        for (int j = 0; j < m; j++) {
            resultBuilder.append("Cột ").append(j).append(": ").append(count[j]).append(" số nguyên tố\n");
        }

        tvMatrixResult.setText(resultBuilder.toString());
        tvMatrixResult.setTextColor(getResources().getColor(android.R.color.black));
    }

    // Quick sort implementation for array sorting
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

    private void sort(int[] arr) {
        quickSort(arr, 0, arr.length - 1);
    }

    // Check if a number is prime
    private boolean checkPrime(int x) {
        if (x <= 1) return false;
        if (x == 2) return true;
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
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
