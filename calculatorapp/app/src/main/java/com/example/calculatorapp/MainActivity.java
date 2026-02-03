package com.example.calculatorapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNum1, etNum2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNum1 = findViewById(R.id.etNum1);
        etNum2 = findViewById(R.id.etNum2);
    }

    public void add(View view) {
        calculate("+");
    }

    public void subtract(View view) {
        calculate("-");
    }

    public void multiply(View view) {
        calculate("*");
    }

    public void divide(View view) {
        calculate("/");
    }

    private void calculate(String operator) {
        double num1 = Double.parseDouble(etNum1.getText().toString());
        double num2 = Double.parseDouble(etNum2.getText().toString());
        double result = 0;

        switch (operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/": result = num1 / num2; break;
        }

        String expression = num1 + " " + operator + " " + num2 + " = " + result;

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("result", expression);
        startActivity(intent);
    }
}
