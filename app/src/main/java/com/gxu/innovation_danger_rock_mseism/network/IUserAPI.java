package com.gxu.innovation_danger_rock_mseism.network;

import com.gxu.innovation_danger_rock_mseism.data.response.LoginResponse;

import retrofit2.Call;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface IUserAPI {

    @POST("/api/user/login")
    Call<LoginResponse> login(@Query(value = "username")String username,
                              @Query(value = "password")String password);

    @POST("/api/user/bindResID")
    Call<LoginResponse> bindResID(@Query("username") String username,
                                 @Query("password") String password,
                                 @Query("resId") String resId);
}
