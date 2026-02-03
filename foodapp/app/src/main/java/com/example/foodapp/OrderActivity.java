package com.example.foodapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class OrderActivity extends AppCompatActivity {

    TextView tvOrder, tvTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        tvOrder = findViewById(R.id.tvOrder);
        tvTotal = findViewById(R.id.tvTotal);

        ArrayList<String> orderList = getIntent().getStringArrayListExtra("order");
        int total = getIntent().getIntExtra("total", 0);

        StringBuilder orderText = new StringBuilder("Items Ordered:\n\n");

        if (orderList != null) {
            for (String item : orderList) {
                orderText.append(item).append("\n");
            }
        }

        tvOrder.setText(orderText.toString());
        tvTotal.setText("Total Cost: ₹" + total);
    }
}
