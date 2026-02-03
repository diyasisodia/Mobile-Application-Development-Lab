package com.example.news;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class EntertainmentFragment extends Fragment {

    public EntertainmentFragment() {
        super(R.layout.fragment_news);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textView = view.findViewById(R.id.txtNews);
        textView.setText(
                "Entertainment News:\n\n" +
                        "• New movie releases\n" +
                        "• OTT series trending\n" +
                        "• Celebrity interviews"
        );
    }
}
