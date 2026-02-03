package com.example.layout;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    LinearLayout linearScreen;
    RelativeLayout relativeScreen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        linearScreen = findViewById(R.id.linearScreen);
        relativeScreen = findViewById(R.id.relativeScreen);

        tabLayout.addTab(tabLayout.newTab().setText("LinearLayout"));
        tabLayout.addTab(tabLayout.newTab().setText("RelativeLayout"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    linearScreen.setVisibility(View.VISIBLE);
                    relativeScreen.setVisibility(View.GONE);
                } else {
                    linearScreen.setVisibility(View.GONE);
                    relativeScreen.setVisibility(View.VISIBLE);
                }
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }
}
