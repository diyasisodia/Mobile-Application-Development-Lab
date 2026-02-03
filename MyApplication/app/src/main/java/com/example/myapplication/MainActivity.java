package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvLifecycle;
    Button btnSecond, btnFinish, btnClear;
    String TAG = "LifecycleDemo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLifecycle = findViewById(R.id.tvLifecycle);
        btnSecond = findViewById(R.id.btnSecond);
        btnFinish = findViewById(R.id.btnFinish);
        btnClear = findViewById(R.id.btnClear);

        showEvent("onCreate()");

        btnSecond.setOnClickListener(v ->
                startActivity(new Intent(this, SecondActivity.class)));

        btnFinish.setOnClickListener(v -> finish());

        btnClear.setOnClickListener(v ->
                tvLifecycle.setText("Activity Lifecycle Events:"));
    }

    @Override
    protected void onStart() {
        super.onStart();
        showEvent("onStart()");
    }

    @Override
    protected void onResume() {
        super.onResume();
        showEvent("onResume()");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "onPause()", Toast.LENGTH_SHORT).show();
        Log.d(TAG, "onPause()");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(this, "onStop()", Toast.LENGTH_SHORT).show();
        Log.d(TAG, "onStop()");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(this, "onDestroy()", Toast.LENGTH_SHORT).show();
        Log.d(TAG, "onDestroy()");
    }

    private void showEvent(String event) {
        tvLifecycle.append("\n" + event);
        Toast.makeText(this, event, Toast.LENGTH_SHORT).show();
        Log.d(TAG, event);
    }
}
