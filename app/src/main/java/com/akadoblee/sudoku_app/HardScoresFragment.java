package com.akadoblee.sudoku_app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class HardScoresFragment extends Fragment {

    /* --- Atributos --- */
    private LinearLayout scoresContainer;
    private TextView tvEmptyState;
    private List<Score> scores = new ArrayList<>();

    /* --- Método de creación de la vista --- */
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_scores, container, false);
        scoresContainer = view.findViewById(R.id.scores_container);
        tvEmptyState = view.findViewById(R.id.tv_empty_state);
        return view;

    }

    /* --- Mostrar las puntuaciones en la tab --- */
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);
        updateScoresDisplay();

    }

    /* --- Cargar las puntuaciones --- */
    @Override
    public void onResume() {

        super.onResume();
        
        if (getActivity() instanceof ScoresActivity) {

            ScoresActivity activity = (ScoresActivity) getActivity();
            List<Score> allScores = activity.getAllScores();

            if (allScores != null && !allScores.isEmpty()) {

                setScores(allScores);

            }

        }

    }

    /* --- Filtrar y mostrar solo puntuaciones de dificultad difícil --- */
    public void setScores(List<Score> allScores) {

        scores.clear();

        for (Score score : allScores) {

            String mode = score.getMode();

            if (mode != null && mode.trim().equalsIgnoreCase("hard")) {

                scores.add(score);

            }

        }

        /* --- Ordenar por tiempo (menor a mayor) --- */
        Collections.sort(scores, new Comparator<Score>() {

            @Override
            public int compare(Score s1, Score s2) {

                return Integer.compare(s1.getSecondsSpent(), s2.getSecondsSpent());

            }

        });

        updateScoresDisplay();

    }

    /* --- Actualizar las puntuaciones --- */
    private void updateScoresDisplay() {
        if (scoresContainer != null) {
            scoresContainer.removeAllViews();

            if (scores.isEmpty()) {
                tvEmptyState.setVisibility(View.VISIBLE);
                tvEmptyState.setText("No hay puntuaciones registradas\nen la dificultad Difícil");
            } else {
                tvEmptyState.setVisibility(View.GONE);

                /* --- Ranking de los 10 mejores --- */
                for (int i = 0; i < Math.min(scores.size(), 10); i++) {

                    Score score = scores.get(i);
                    View scoreItem = LayoutInflater.from(getContext()).inflate(R.layout.item_score, scoresContainer, false);

                    TextView tvRank = scoreItem.findViewById(R.id.tv_rank);
                    TextView tvPlayerName = scoreItem.findViewById(R.id.tv_player_name);
                    TextView tvTime = scoreItem.findViewById(R.id.tv_time);

                    tvRank.setText(String.valueOf(i + 1));
                    tvPlayerName.setText(score.getName());
                    tvTime.setText(score.getFormattedTime());

                    scoresContainer.addView(scoreItem);
                }

            }

        }

    }
    
}