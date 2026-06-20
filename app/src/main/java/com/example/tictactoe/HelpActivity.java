package com.example.tictactoe;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * HelpActivity displays static instructions explaining how to play the game.
 */
public class HelpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        Button btnBack = findViewById(R.id.btnHelpBack);
        btnBack.setOnClickListener(v -> finish());
    }
}
