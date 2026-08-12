package com.gxu.innovation_danger_rock_mseism.model;


import android.content.SharedPreferences;
import android.util.Log;

import com.gxu.innovation_danger_rock_mseism.app.GxuInnovationApplication;
import com.gxu.innovation_danger_rock_mseism.data.response.LoginResponse;
import com.gxu.innovation_danger_rock_mseism.network.IUserAPI;
import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;
import com.gxu.innovation_danger_rock_mseism.util.AESUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.Objects;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserModel {

    private final String TAG = getClass().getSimpleName();
    private IUserAPI iUserAPI;

    private UserModel(){
        iUserAPI = RetrofitManager.getRetrofit().create(IUserAPI.class);
    }

    public static UserModel getInstance(){
        return UserModelHolder.sInstance;
    }

    private static class UserModelHolder{
        private static final UserModel sInstance = new UserModel();
    }

    public void login(String name, String password){
        String encryptedPwd = AESUtils.encrypt("gxu-key123456789", password);
        Call<LoginResponse> call = iUserAPI.login(name, encryptedPwd);

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null){
                    EventBus.getDefault().post(response.body());
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Log.d(TAG, Objects.requireNonNull(t.getLocalizedMessage()));
            }
        });
    }


    public void bindResID(String name, String password,String resid){
        String encryptedPwd = AESUtils.encrypt("gxu-key123456789", password);
        Call<LoginResponse> call = iUserAPI.bindResID(name, encryptedPwd,resid);
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null){
                    EventBus.getDefault().post(response.body());
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                Log.d(TAG, Objects.requireNonNull(t.getLocalizedMessage()));
            }
        });
    }


    public String getToken(){
        SharedPreferences sharedPreferences = GxuInnovationApplication.getAppContext().getSharedPreferences("LoginInformation", 0);
        return sharedPreferences.getString("token", "");
    }
}
