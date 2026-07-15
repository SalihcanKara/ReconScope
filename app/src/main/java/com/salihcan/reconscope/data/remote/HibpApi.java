package com.salihcan.reconscope.data.remote;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

// HIBP Pwned Passwords - k-anonymity uc noktasi (ucretsiz, anahtarsiz).
public interface HibpApi {

    // range/{ilk5hane} -> "SUFFIX:SAYI" satirlari doner
    @GET("range/{prefix}")
    Call<ResponseBody> getRange(@Path("prefix") String prefix);
}