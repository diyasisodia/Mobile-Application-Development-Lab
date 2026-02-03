package com.example.view;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    GridView gridView;
    TableLayout tableLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        listView = findViewById(R.id.listView);
        gridView = findViewById(R.id.gridView);
        tableLayout = findViewById(R.id.tableLayout);

        // Tabs
        tabLayout.addTab(tabLayout.newTab().setText("ListView"));
        tabLayout.addTab(tabLayout.newTab().setText("GridView"));
        tabLayout.addTab(tabLayout.newTab().setText("TableLayout"));

        setupListView();
        setupGridView();
        setupTableLayout();

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                listView.setVisibility(View.GONE);
                gridView.setVisibility(View.GONE);
                tableLayout.setVisibility(View.GONE);

                if (tab.getPosition() == 0)
                    listView.setVisibility(View.VISIBLE);
                else if (tab.getPosition() == 1)
                    gridView.setVisibility(View.VISIBLE);
                else
                    tableLayout.setVisibility(View.VISIBLE);
            }

            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void setupListView() {
        String[] countries = {
                "American Samoa", "El Salvador", "Saint Helena",
                "Saint Lucia", "Samoa", "San Marino", "Saudi Arabia"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        countries);

        listView.setAdapter(adapter);
    }

    private void setupGridView() {
        int[] images = {
                R.drawable.dog1,
                R.drawable.dog2,
                R.drawable.dog3,
                R.drawable.dog4,
                R.drawable.dog5
        };

        gridView.setAdapter(new ImageAdapter(this, images));
    }

    private void setupTableLayout() {
        for (int i = 1; i <= 4; i++) {
            TableRow row = new TableRow(this);

            TextView col1 = new TextView(this);
            col1.setText("Row " + i);
            col1.setPadding(20, 20, 20, 20);

            TextView col2 = new TextView(this);
            col2.setText("Data " + i);
            col2.setPadding(20, 20, 20, 20);

            row.addView(col1);
            row.addView(col2);
            tableLayout.addView(row);
        }
    }
}
