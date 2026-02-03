package com.example.foodapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    CheckBox cbPizza, cbBurger, cbPasta, cbCoffee;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cbPizza = findViewById(R.id.cbPizza);
        cbBurger = findViewById(R.id.cbBurger);
        cbPasta = findViewById(R.id.cbPasta);
        cbCoffee = findViewById(R.id.cbCoffee);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {

            ArrayList<String> orderList = new ArrayList<>();
            int totalCost = 0;

            if (cbPizza.isChecked()) {
                orderList.add("Pizza - ₹200");
                totalCost += 200;
            }
            if (cbBurger.isChecked()) {
                orderList.add("Burger - ₹150");
                totalCost += 150;
            }
            if (cbPasta.isChecked()) {
                orderList.add("Pasta - ₹180");
                totalCost += 180;
            }
            if (cbCoffee.isChecked()) {
                orderList.add("Coffee - ₹100");
                totalCost += 100;
            }

            // Disable further changes
            cbPizza.setEnabled(false);
            cbBurger.setEnabled(false);
            cbPasta.setEnabled(false);
            cbCoffee.setEnabled(false);
            btnSubmit.setEnabled(false);

            Intent intent = new Intent(MainActivity.this, OrderActivity.class);
            intent.putStringArrayListExtra("order", orderList);
            intent.putExtra("total", totalCost);
            startActivity(intent);
        });
    }
}
