package com.gxu.innovation_danger_rock_mseism.network;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitManager {

    private static Retrofit sRetrofit;
    private static OkHttpClient sClient;

    public static void init(){
        if (sRetrofit == null){
            sClient = new OkHttpClient.Builder()
                    .addNetworkInterceptor(new TokenRequestInterceptor())
                    .build();

            sRetrofit = new Retrofit.Builder()
                   .baseUrl("http://139.224.28.1:8080")
                    //.baseUrl("http://192.168.43.27:8080")
                    .addConverterFactory(GsonConverterFactory.create())
                    .client(sClient)
                    .build();
        }
    }

    public static Retrofit getRetrofit(){
        return sRetrofit;
    }

}
