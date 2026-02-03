package com.example.sports;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ListView listViewSports;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listViewSports = findViewById(R.id.listViewSports);

        // List of sports
        String[] sports = {
                "Cricket",
                "Football",
                "Basketball",
                "Tennis",
                "Hockey",
                "Badminton"
        };

        // Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                sports
        );

        listViewSports.setAdapter(adapter);

        // Item click listener
        listViewSports.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                String selectedSport = sports[position];

                Toast.makeText(MainActivity.this,
                        "Selected sport: " + selectedSport,
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
