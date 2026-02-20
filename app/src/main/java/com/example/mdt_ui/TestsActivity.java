package com.example.mdt_ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class TestsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tests);

        // Back button only
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }
}
