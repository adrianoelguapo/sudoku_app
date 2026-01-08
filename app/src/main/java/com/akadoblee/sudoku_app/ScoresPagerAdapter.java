package com.akadoblee.sudoku_app;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;

public class ScoresPagerAdapter extends FragmentPagerAdapter {

    /* --- Atributos --- */
    private final int NUM_TABS = 3;
    private List<Score> allScores;
    private EasyScoresFragment easyFragment;
    private MediumScoresFragment mediumFragment;
    private HardScoresFragment hardFragment;

    /* --- Constructor --- */
    public ScoresPagerAdapter(@NonNull FragmentManager fm, List<Score> scores) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
        this.allScores = scores;

        /* --- Crear instancias para cada una de las dificultades --- */
        easyFragment = new EasyScoresFragment();
        mediumFragment = new MediumScoresFragment();
        hardFragment = new HardScoresFragment();

        /* --- Pasar las puntuaciones a cada tab --- */
        updateFragmentsWithScores();
    }

    /* --- Devolver la tab correspondiente ---  */
    @NonNull
    @Override
    public Fragment getItem(int position) {

        switch (position) {

            case 0:
                return easyFragment;

            case 1:
                return mediumFragment;

            case 2:
                return hardFragment;

            default:
                return easyFragment;

        }

    }

    /* --- Devolver el número de tabs --- */
    @Override
    public int getCount() {

        return NUM_TABS;

    }

    /* --- Devolver el título de la tab --- */
    @Override
    public CharSequence getPageTitle(int position) {

        switch (position) {

            case 0:
                return "FÁCIL";

            case 1:
                return "MEDIO";

            case 2:
                return "DIFÍCIL";

            default:
                return null;

        }

    }

    /* --- Actualizar las puntuaciones en todos los fragments --- */
    public void updateScores(List<Score> newScores) {
        this.allScores = newScores;
        updateFragmentsWithScores();
        notifyDataSetChanged();
    }

    /* --- Método para que las tabs obtengan las puntuaciones cuando estén listas --- */
    public List<Score> getScores() {

        return allScores;

    }

    /* --- Actualizar las puntuaciones en todos las tabs --- */
    private void updateFragmentsWithScores() {

        if (easyFragment != null && easyFragment.isAdded()) {

            easyFragment.setScores(allScores);

        }

        if (mediumFragment != null && mediumFragment.isAdded()) {

            mediumFragment.setScores(allScores);

        }

        if (hardFragment != null && hardFragment.isAdded()) {

            hardFragment.setScores(allScores);

        }

    }
    
}