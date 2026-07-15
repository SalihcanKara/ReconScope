package com.salihcan.reconscope.data.remote;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

// API nesnelerini tek yerden uretiyoruz.
public class ApiClient {

    public static HibpApi hibp() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.pwnedpasswords.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        return retrofit.create(HibpApi.class);
    }
}