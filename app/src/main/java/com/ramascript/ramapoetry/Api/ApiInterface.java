package com.ramascript.ramapoetry.Api;

import com.ramascript.ramapoetry.Response.GetPoetryResponse;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;

public interface ApiInterface {
    @Headers({"Content-type: application/json; charset=UTF-8"})
    @GET("getpoetry.php")
    Call<GetPoetryResponse> getpoetry();
}
