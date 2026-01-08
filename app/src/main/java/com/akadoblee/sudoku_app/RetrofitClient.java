package com.akadoblee.sudoku_app;

import android.util.Log;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import java.util.concurrent.TimeUnit;

public class RetrofitClient {

    /* --- Atributos --- */
    private static Retrofit retrofit = null;
    private static final String BASE_URL = "http://172.30.240.1:3000/";

    public static ScoreService getScoreService() {


        if (retrofit == null) {

            /* --- Logs HTTP --- */
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            /* --- Cliente OkHttp --- */
            OkHttpClient okHttpClient = new OkHttpClient.Builder().connectTimeout(30, TimeUnit.SECONDS).readTimeout(30, TimeUnit.SECONDS).writeTimeout(30, TimeUnit.SECONDS).addInterceptor(loggingInterceptor).build();

            try {

                retrofit = new Retrofit.Builder().baseUrl(BASE_URL).client(okHttpClient).addConverterFactory(GsonConverterFactory.create()).build();

                Log.d("RetrofitClient", "Retrofit creado con URL: " + BASE_URL);

            } catch (Exception e) {

                Log.e("RetrofitClient", "Error al crear Retrofit: " + e.getMessage());
                e.printStackTrace();

            }

        }

        return retrofit.create(ScoreService.class);

    }

}