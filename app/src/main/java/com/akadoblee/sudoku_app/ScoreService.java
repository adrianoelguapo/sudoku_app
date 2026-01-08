package com.akadoblee.sudoku_app;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ScoreService {

    /* --- Obtener puntuaciones --- */
    @GET("api/scores")
    Call<List<Score>> getScores();

    /* --- Crear una nueva puntuación --- */
    @POST("api/scores")
    Call<Score> createScore(@Body Score score);
}