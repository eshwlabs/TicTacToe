package com.example.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MenuActivity is the entry point of the application.
 * It presents three options: Play Game, Help, and About,
 * and routes the user to the corresponding screen.
 */
public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnPlay = findViewById(R.id.btnPlay);
        Button btnHelp = findViewById(R.id.btnHelp);
        Button btnAbout = findViewById(R.id.btnAbout);

        btnPlay.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, GameActivity.class)));

        btnHelp.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, HelpActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, AboutActivity.class)));
    }
}
