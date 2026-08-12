package com.gxu.innovation_danger_rock_mseism.model;


import android.util.Log;

import com.gxu.innovation_danger_rock_mseism.network.LoginAPI;
import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class UserDataModel {

    private final String TAG = getClass().getSimpleName();
    private LoginAPI LoginAPI;
    private String token;

    private UserDataModel(){
        LoginAPI = RetrofitManager.getRetrofit().create(LoginAPI.class);
    }

    public static UserDataModel getInstance(){
        return UserDataModelHolder.sInstance;
    }


    private static class UserDataModelHolder{
        private static final UserDataModel sInstance = new UserDataModel();
    }

    public String gettoken(String username,String password)
    {
        Call<ResponseBody> call = LoginAPI.gettoken(username,password);
             call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        try {
                            String result = response.body().string();
                            JSONObject rootObject = new JSONObject(result);
                            JSONObject payload=rootObject.getJSONObject("payload");
                            token=payload.getString("token");
                            Log.d("token", token);
                        } catch (IOException | JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {
                    Log.d("testdata", t.getLocalizedMessage());
                }
            });
        return token;
        }

}
