package com.akadoblee.sudoku_app;

import android.os.Handler;

public class GameTimer {

    public interface TimerCallback {

        void onTick(long seconds);

    }

    /* --- Atributos --- */
    private Handler handler;
    private Runnable timerRunnable;
    private long startTime;
    private long elapsedSeconds = 0;
    private boolean isRunning = false;
    private TimerCallback callback;

    /* --- Constructor --- */
    public GameTimer(TimerCallback callback) {

        this.callback = callback;
        this.handler = new Handler();

    }

    /* --- Iniciar crono --- */
    public void start() {
        if (!isRunning) {
            startTime = System.currentTimeMillis() - (elapsedSeconds * 1000);
            isRunning = true;

            timerRunnable = new Runnable() {
                @Override
                public void run() {
                    if (isRunning) {
                        long currentTime = System.currentTimeMillis();
                        elapsedSeconds = (currentTime - startTime) / 1000;

                        if (callback != null) {
                            callback.onTick(elapsedSeconds);
                        }

                        handler.postDelayed(this, 1000);
                    }
                }
            };

            handler.post(timerRunnable);
        }
    }

    /* --- Parar crono --- */
    public void stop() {
        isRunning = false;
        if (handler != null && timerRunnable != null) {

            handler.removeCallbacks(timerRunnable);

        }

    }

    /* --- Devolver segundos transcurridos --- */
    public long getElapsedSeconds() {

        return elapsedSeconds;

    }

    /* --- Devolver el estado del crono --- */
    public boolean isRunning() {

        return isRunning;

    }
    
}