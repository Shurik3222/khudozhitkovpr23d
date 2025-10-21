package com.example.khudozhitkovpr23;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private String currentNumber = "0";
    private String currentOperator = "";
    private String previousNumber = "";
    private boolean isNewCalculation = true;
    private boolean hasDecimal = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();
        setupNumberButtons();
        setupOperatorButtons();
        setupFunctionButtons();
    }

    private void initializeViews() {
        tvResult = findViewById(R.id.tvResult);
    }

    private void setupNumberButtons() {
        int[] numberButtonIds = {
                R.id.btnZero, R.id.btnOne, R.id.btnTwo, R.id.btnThree, R.id.btnFour,
                R.id.btnFive, R.id.btnSix, R.id.btnSeven, R.id.btnEight, R.id.btnNine
        };

        for (int i = 0; i < numberButtonIds.length; i++) {
            final int number = i;
            findViewById(numberButtonIds[i]).setOnClickListener(v -> appendNumber(String.valueOf(number)));
        }
    }

    private void setupOperatorButtons() {
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculateResult());
        findViewById(R.id.asas).setOnClickListener(v -> setOperator("/"));
    }

    private void setupFunctionButtons() {
        findViewById(R.id.btnDecimal).setOnClickListener(v -> addDecimalPoint());
        findViewById(R.id.btnClear).setOnClickListener(v -> clearAll());
    }

    private void appendNumber(String number) {
        if (isNewCalculation) {
            currentNumber = number;
            isNewCalculation = false;
        } else {
            if (currentNumber.equals("0")) {
                currentNumber = number;
            } else {
                currentNumber += number;
            }
        }
        updateDisplay();
    }

    private void addDecimalPoint() {
        if (!hasDecimal) {
            if (isNewCalculation) {
                currentNumber = "0.";
                isNewCalculation = false;
            } else {
                currentNumber += ".";
            }
            hasDecimal = true;
            updateDisplay();
        }
    }

    private void setOperator(String operator) {
        if (!currentOperator.isEmpty() && !isNewCalculation) {
            calculateResult();
        }

        previousNumber = currentNumber;
        currentOperator = operator;
        isNewCalculation = true;
        hasDecimal = false;
        updateExpression();

    }

    private void calculateResult() {
        if (previousNumber.isEmpty() || currentOperator.isEmpty()) {
            return;
        }

        double result = 0;
        double prev = Double.parseDouble(previousNumber);
        double current = Double.parseDouble(currentNumber);

        try {
            switch (currentOperator) {
                case "+":
                    result = prev + current;
                    break;
                case "-":
                    result = prev - current;
                    break;
                case "×":
                    result = prev * current;
                    break;
                case "/":
                    if (current == 0) {
                        tvResult.setText("Error");
                        return;
                    }
                    result = prev / current;
                    break;
            }

            if (result == (long) result) {
                currentNumber = String.valueOf((long) result);
            } else {
                currentNumber = String.valueOf(result);
            }

            tvResult.setText(currentNumber);

            currentOperator = "";
            previousNumber = "";
            isNewCalculation = true;
            hasDecimal = currentNumber.contains(".");

        } catch (Exception e) {
            tvResult.setText("Error");
        }
    }

    private void clearAll() {
        currentNumber = "0";
        previousNumber = "";
        currentOperator = "";
        isNewCalculation = true;
        hasDecimal = false;
        tvResult.setText("0");
    }

    private void toggleSign() {
        if (!currentNumber.equals("0")) {
            if (currentNumber.startsWith("-")) {
                currentNumber = currentNumber.substring(1);
            } else {
                currentNumber = "-" + currentNumber;
            }
            updateDisplay();
        }
    }

    private void updateDisplay() {
        tvResult.setText(currentNumber);
    }

    private void updateExpression() {
        String expression = previousNumber + " " + currentOperator;
    }
}