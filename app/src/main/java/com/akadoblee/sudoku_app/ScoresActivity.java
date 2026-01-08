package com.akadoblee.sudoku_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ScoresActivity extends AppCompatActivity {

    /* --- Atributos --- */
    private ScoresPagerAdapter adapter;
    private List<Score> allScores = new ArrayList<>();

    /* --- Método que se ejecuta al crear la actividad --- */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scores);

        /* --- Configurar vista y tabs --- */
        ViewPager viewPager = findViewById(R.id.view_pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);

        /* --- Inicializar adapter con lista vacía --- */
        adapter = new ScoresPagerAdapter(getSupportFragmentManager(), allScores);
        viewPager.setAdapter(adapter);
        tabLayout.setupWithViewPager(viewPager);

        /* --- Botón para volver al menú --- */
        Button btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                finish();

            }

        });

        /* --- Cargar puntuaciones desde la API --- */
        loadScoresFromAPI();
    }

    /* --- Cargar puntuaciones desde el servidor --- */
    private void loadScoresFromAPI() {

        ScoreService scoreService = RetrofitClient.getScoreService();
        Call<List<Score>> call = scoreService.getScores();

        call.enqueue(new Callback<List<Score>>() {

            @Override
            public void onResponse(Call<List<Score>> call, Response<List<Score>> response) {

                if (response.isSuccessful() && response.body() != null) {

                    allScores = response.body();
                    adapter.updateScores(allScores);

                } else {

                    Toast.makeText(ScoresActivity.this, "Error al cargar puntuaciones", Toast.LENGTH_SHORT).show();

                }

            }

            @Override
            public void onFailure(Call<List<Score>> call, Throwable t) {

                Toast.makeText(ScoresActivity.this, "Error de conexión: " + t.getMessage(), Toast.LENGTH_LONG).show();

            }

        });

    }

    /* Método público para que las tabs obtengan las puntuaciones */
    public List<Score> getAllScores() {

        return allScores;

    }

}