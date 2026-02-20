package com.example.mdt_ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DiagnosticsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diagnostics);

        // Back button
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        // Progressive disclosure
        View btnMore = findViewById(R.id.btn_more);
        View details = findViewById(R.id.details_container);
        TextView arrow = findViewById(R.id.more_arrow);

        btnMore.setOnClickListener(v -> {
            if (details.getVisibility() == View.VISIBLE) {
                details.setVisibility(View.GONE);
                arrow.setText("▼");
            } else {
                details.setVisibility(View.VISIBLE);
                arrow.setText("▲");
            }
        });
    }
}
