package com.example.lab4androidversions;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLollipop, btnMarshmallow, btnOreo, btnPie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnLollipop = findViewById(R.id.btnLollipop);
        btnOreo = findViewById(R.id.btnOreo);


        btnLollipop.setOnClickListener(v ->
                showToast("Android Lollipop", R.drawable.android_lollipop));

        btnOreo.setOnClickListener(v ->
                showToast("Android Oreo", R.drawable.android_oreo));

    }

    private void showToast(String versionName, int imageRes) {

        LayoutInflater inflater = getLayoutInflater();
        View layout = inflater.inflate(R.layout.custom_toast, null);

        ImageView image = layout.findViewById(R.id.toastImage);
        TextView text = layout.findViewById(R.id.toastText);

        image.setImageResource(imageRes);
        text.setText(versionName);

        Toast toast = new Toast(getApplicationContext());
        toast.setDuration(Toast.LENGTH_SHORT);
        toast.setView(layout);
        toast.show();
    }
}
