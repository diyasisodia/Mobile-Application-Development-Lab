package com.example.news;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
public class TopStoriesFragment extends Fragment {

    public TopStoriesFragment() {
        super(R.layout.fragment_news);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView = view.findViewById(R.id.txtNews);
        textView.setText(
                "Top Stories:\n\n" +
                        "• Global markets rally\n" +
                        "• New education policy announced\n" +
                        "• Technology trends in 2026"
        );
    }
}
