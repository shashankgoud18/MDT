package com.example.mdt_ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Navigation card click listeners
        findViewById(R.id.btn_overview).setOnClickListener(v ->
            startActivity(new Intent(this, OverviewActivity.class)));

        findViewById(R.id.btn_diagnostics).setOnClickListener(v ->
            startActivity(new Intent(this, DiagnosticsActivity.class)));

        findViewById(R.id.btn_tests).setOnClickListener(v ->
            startActivity(new Intent(this, TestsActivity.class)));

        findViewById(R.id.btn_about).setOnClickListener(v ->
            startActivity(new Intent(this, AboutActivity.class)));

        findViewById(R.id.btn_settings).setOnClickListener(v ->
            startActivity(new Intent(this, SettingsActivity.class)));
    }
}