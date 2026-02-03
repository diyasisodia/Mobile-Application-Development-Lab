package com.example.news;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SportsFragment extends Fragment {

    public SportsFragment() {
        super(R.layout.fragment_news);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView textView = view.findViewById(R.id.txtNews);
        textView.setText(
                "Sports News:\n\n" +
                        "• India wins T20 series\n" +
                        "• Football league highlights\n" +
                        "• Olympic preparation updates"
        );
    }
}
