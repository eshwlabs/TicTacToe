package com.example.tictactoe;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * AboutActivity displays static information about the app:
 * its purpose, version, and the design approach used to build it.
 */
public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        Button btnBack = findViewById(R.id.btnAboutBack);
        btnBack.setOnClickListener(v -> finish());
    }
}
