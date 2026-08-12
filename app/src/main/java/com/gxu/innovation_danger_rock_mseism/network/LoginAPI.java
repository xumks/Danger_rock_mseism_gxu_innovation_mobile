package com.gxu.innovation_danger_rock_mseism.network;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface LoginAPI {

    @POST("/api/user/login")
    Call<ResponseBody> gettoken(@Query("username") String username,
                                @Query("password") String password);



}
