package com.akadoblee.sudoku_app;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class NewGameActivity extends AppCompatActivity {

    /* --- Atributos --- */
    private EditText etPlayerName;
    private Spinner spinnerDifficulty;

    /* --- Método que se ejecuta al crear la actividad --- */
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_game);

        /* --- Iniciar vistas --- */
        etPlayerName = findViewById(R.id.et_player_name);
        spinnerDifficulty = findViewById(R.id.spinner_difficulty);
        Button btnStartGame = findViewById(R.id.btn_start_game);
        Button btnBack = findViewById(R.id.btn_back);

        /* --- Configurar desplegable con las dificultades --- */
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this, R.array.difficulty_array, R.layout.spinner_item);
        adapter.setDropDownViewResource(R.layout.spinner_item);
        spinnerDifficulty.setAdapter(adapter);

        /* --- Botón para volver--- */
        btnBack.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                finish();

            }

        });

        /* --- Botón para comenzar el juego --- */
        btnStartGame.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View v) {

                String playerName = etPlayerName.getText().toString().trim();
                String difficulty = spinnerDifficulty.getSelectedItem().toString();

                /* --- Validar que se haya ingresado un nombre --- */
                if (playerName.isEmpty()) {

                    Toast.makeText(NewGameActivity.this, "Por favor, introduce tu nombre", Toast.LENGTH_SHORT).show();
                    return;

                }

                /* --- Validar que el nombre no sea muy largo --- */
                if (playerName.length() > 15) {
                    Toast.makeText(NewGameActivity.this,
                            "El nombre no puede tener más de 15 caracteres", Toast.LENGTH_SHORT).show();
                    return;
                }

                /* --- Iniciar el juego con los datos del usuario --- */
                Intent intent = new Intent(NewGameActivity.this, GameActivity.class);
                intent.putExtra("PLAYER_NAME", playerName);
                intent.putExtra("DIFFICULTY", difficulty);
                startActivity(intent);

                /* --- Cerrar actividad --- */
                finish();
            }

        });

    }

    /* --- Manejar el botón de atrás de Android --- */
    @Override
    public void onBackPressed() {

        super.onBackPressed();
        finish();

    }

}