package com.akadoblee.sudoku_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    /* --- Método que se ejecuta al crear la actividad --- */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        /* --- Botones --- */
        Button newGameButton = findViewById(R.id.btn_new_game);
        Button scoresButton = findViewById(R.id.btn_scores);
        Button howToPlayButton = findViewById(R.id.btn_how_to_play);
        Button backButton = findViewById(R.id.btn_back_to_main);

        /* --- Botón para iniciar una nueva partida --- */
        newGameButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MenuActivity.this, NewGameActivity.class);
                startActivity(intent);

            }

        });

        /* --- Botón para ver las puntuaciones --- */
        scoresButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MenuActivity.this, ScoresActivity.class);
                startActivity(intent);

            }

        });

        /* --- Botón para ver las instrucciones --- */
        howToPlayButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                Intent intent = new Intent(MenuActivity.this, HowToPlayActivity.class);
                startActivity(intent);

            }

        });

        /* --- Botón para volver al menú principal --- */
        backButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                finish();

            }

        });

    }
    
}