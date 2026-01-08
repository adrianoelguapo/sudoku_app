package com.akadoblee.sudoku_app;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class GameActivity extends AppCompatActivity {

    /* --- Atributos --- */
    private BoardView boardView;
    private TextView tvTimer;
    private Button btnCheck, btnHint, btnBack;
    private GameTimer gameTimer;
    private String playerName;
    private String difficulty;
    private int hintsRemaining = 10;
    private long elapsedSeconds = 0;

    /* --- Método de creación de la vista --- */
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        /* --- Obtener datos del jugador desde la actividad anterior --- */
        playerName = getIntent().getStringExtra("PLAYER_NAME");
        difficulty = getIntent().getStringExtra("DIFFICULTY");

        /* --- Iniciar elementos de la vista --- */
        boardView = findViewById(R.id.board_view);
        tvTimer = findViewById(R.id.tv_timer);
        btnCheck = findViewById(R.id.btn_check);
        btnHint = findViewById(R.id.btn_hint);
        btnBack = findViewById(R.id.btn_back);

        /* --- Configurar botón de pistasegún la dificultad --- */
        hintsRemaining = difficulty.equals("Easy") ? 10 : 0;

        if (difficulty.equals("Easy")) {

            btnHint.setVisibility(View.VISIBLE);
            btnHint.setText("Pista (" + hintsRemaining + ")");

        } else {

            btnHint.setVisibility(View.GONE);

        }

        /* --- Configurar el tablero --- */
        boardView.setDifficulty(difficulty);
        boardView.generateNewBoard();

        /* --- Iniciar tiempo --- */
        gameTimer = new GameTimer(new GameTimer.TimerCallback() {

            @Override
            public void onTick(long seconds) {

                elapsedSeconds = seconds;
                updateTimer(seconds);

            }

        });

        gameTimer.start();

        /* --- Botón de rendirse --- */
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showSurrenderDialog();
            }
        });

        /* --- Botón de comprobar solución --- */
        btnCheck.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                if (boardView.isBoardComplete()) {

                    if (boardView.checkSolution()) {

                        gameTimer.stop();
                        saveScoreToAPI();
                        showWinDialog();

                    } else {

                        Toast.makeText(GameActivity.this, "La solución no es correcta", Toast.LENGTH_SHORT).show();

                    }

                } else {

                    Toast.makeText(GameActivity.this, "Completa todos los números primero", Toast.LENGTH_SHORT).show();

                }

            }

        });

        /* --- Botón de pista --- */
        btnHint.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                if (difficulty.equals("Easy")) {

                    if (hintsRemaining > 0) {

                        if (boardView.useHint()) {

                            hintsRemaining--;
                            btnHint.setText("Pista (" + hintsRemaining + ")");
                            Toast.makeText(GameActivity.this, "Pistas restantes: " + hintsRemaining, Toast.LENGTH_SHORT)
                                    .show();

                            if (hintsRemaining == 0) {

                                btnHint.setEnabled(false);
                                btnHint.setBackgroundTintList(getResources().getColorStateList(R.color.zen_secondary));

                            }

                        } else {

                            Toast.makeText(GameActivity.this, "Selecciona una casilla vacía", Toast.LENGTH_SHORT)
                                    .show();

                        }

                    } else {

                        Toast.makeText(GameActivity.this, "No tienes más pistas", Toast.LENGTH_SHORT).show();

                    }

                } else {

                    Toast.makeText(GameActivity.this, "Las pistas solo están disponibles en modo fácil",
                            Toast.LENGTH_SHORT).show();

                }

            }

        });

        /* --- Forzar una recarga del tablero después de que la vista esté completamente cargada --- */
        boardView.post(new Runnable() {

            @Override
            public void run() {

                boardView.invalidate();

            }

        });

    }

    /* --- Botones de los números --- */
    public void onNumberClick(View view) {

        Button button = (Button) view;
        int number = Integer.parseInt(button.getText().toString());
        boardView.setNumber(number);

        /* --- Verificar si el tablero está completo para habilitar/deshabilitar el botón --- */
        if (boardView.isBoardComplete()) {

            btnCheck.setEnabled(true);
            btnCheck.setBackgroundTintList(getResources().getColorStateList(R.color.zen_primary));

        }

    }

    /* --- Botón para borrar una celda --- */
    public void onClearClick(View view) {

        boardView.setNumber(0);

    }

    /* --- Actualizar el temporizador --- */
    private void updateTimer(long seconds) {

        long minutes = seconds / 60;
        long secs = seconds % 60;
        tvTimer.setText(String.format("%02d:%02d", minutes, secs));

    }

    /* --- Diálogo de rendirse --- */
    private void showSurrenderDialog() {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Rendirse")
                .setMessage("¿Estás seguro de que quieres rendirte?\nSe perderá tu progreso actual.")
                .setPositiveButton("Sí", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .setNegativeButton("No", null)
                .create();

        /* --- Estilar el diálogo --- */
        dialog.show();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1E2442")));

        /* --- Estilar título --- */
        int titleId = getResources().getIdentifier("alertTitle", "id", "android");
        TextView titleView = dialog.findViewById(titleId);

        if (titleView != null) {

            titleView.setTextColor(Color.parseColor("#64B5F6"));

        }

        /* --- Estilar mensaje --- */
        TextView messageView = dialog.findViewById(android.R.id.message);
        if (messageView != null) {

            messageView.setTextColor(Color.parseColor("#E0E6F0"));

        }
        
    }

    private void showWinDialog() {

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("¡Felicidades!")
                .setMessage("¡Has completado el sudoku correctamente!\n" +
                        "Tiempo: " + tvTimer.getText() + "\n" +
                        "Dificultad: " + difficulty + "\n" +
                        "Puntuación guardada en el servidor")
                .setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .create();

        /* --- Estilar el dialog --- */
        dialog.show();
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1E2442")));

        /* --- Estilar título --- */
        int titleId = getResources().getIdentifier("alertTitle", "id", "android");
        TextView titleView = dialog.findViewById(titleId);

        if (titleView != null) {

            titleView.setTextColor(Color.parseColor("#64B5F6"));

        }

        /* --- Estilar mensaje --- */
        TextView messageView = dialog.findViewById(android.R.id.message);
        if (messageView != null) {

            messageView.setTextColor(Color.parseColor("#E0E6F0"));

        }

    }

    /* --- Guardar puntuación en bbdd --- */
    private void saveScoreToAPI() {

        ScoreService scoreService = RetrofitClient.getScoreService();
        Score newScore = new Score(playerName, (int) elapsedSeconds, difficulty);

        Call<Score> call = scoreService.createScore(newScore);
        call.enqueue(new Callback<Score>() {

            @Override
            public void onResponse(Call<Score> call, Response<Score> response) {

                if (response.isSuccessful()) {

                    /* --- Puntuación guardada correctamente --- */

                } else {

                    Toast.makeText(GameActivity.this, "Error al guardar la puntuación", Toast.LENGTH_SHORT).show();

                }

            }

            @Override
            public void onFailure(Call<Score> call, Throwable t) {

                Toast.makeText(GameActivity.this, "Error de conexión al guardar", Toast.LENGTH_SHORT).show();

            }

        });

    }

    /* --- Finalizar el juego --- */
    @Override
    protected void onDestroy() {

        super.onDestroy();
        if (gameTimer != null) {

            gameTimer.stop();

        }

    }

}