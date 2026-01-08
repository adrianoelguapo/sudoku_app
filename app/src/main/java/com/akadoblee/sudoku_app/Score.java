package com.akadoblee.sudoku_app;

import com.google.gson.annotations.SerializedName;

public class Score {

    /* --- Atributos --- */
    @SerializedName("_id")
    private String id;
    private String name;
    @SerializedName("seconds_spent")
    private int secondsSpent;
    private String mode;

    /* --- Constructor --- */
    public Score(String name, int secondsSpent, String mode) {

        this.name = name;
        this.secondsSpent = secondsSpent;
        this.mode = mode;
        
    }

    /* --- Constructor vacío para Gson --- */
    public Score() {}

    /* --- Getters y Setters --- */
    public String getId() {

        return id;

    }

    public void setId(String id) {

        this.id = id;

    }

    public String getName() {

        return name;

    }

    public void setName(String name) {

        this.name = name;

    }

    public int getSecondsSpent() {

        return secondsSpent;

    }

    public void setSecondsSpent(int secondsSpent) {

        this.secondsSpent = secondsSpent;

    }

    public String getMode() {

        return mode;

    }

    public void setMode(String mode) {

        this.mode = mode;

    }

    /* --- Formatear el tiempo --- */
    public String getFormattedTime() {

        int minutes = secondsSpent / 60;
        int seconds = secondsSpent % 60;
        return String.format("%02d:%02d", minutes, seconds);

    }
}