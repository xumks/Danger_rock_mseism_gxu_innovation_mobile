package com.gxu.innovation_danger_rock_mseism.model;



import android.util.Log;

import androidx.annotation.NonNull;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismAlertListResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismCountRateDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismLivenessDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismProductDeviceListResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismRockCrackEnergyDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismSingelWaveResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismWaveDigestListResp;
import com.gxu.innovation_danger_rock_mseism.network.IMSeismAPI;
import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MSeismDataModel {

    private final String TAG = getClass().getSimpleName();
    private IMSeismAPI iMSeismAPI;

    private MSeismDataModel(){
        iMSeismAPI = RetrofitManager.getRetrofit().create(IMSeismAPI.class);
    }

    public static MSeismDataModel getInstance(){
        return MSeismDataModelHolder.sInstance;
    }

    private static class MSeismDataModelHolder{
        private static final MSeismDataModel sInstance = new MSeismDataModel();
    }

    public void fetchMSeismWaveDigestList(String productName, String deviceName,
                                          String start, String end, int offset, int size){
        Call<MSeismWaveDigestListResp> call = iMSeismAPI.fetchMSeismWaveDigestList(productName, deviceName, start, end, offset, size);
        call.enqueue(new Callback<MSeismWaveDigestListResp>() {
            @Override
            public void onResponse(@NonNull Call<MSeismWaveDigestListResp> call,@NonNull Response<MSeismWaveDigestListResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismWaveDigestListResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<MSeismWaveDigestListResp> call,@NonNull Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }



    public void fetchSingleMSeismWaveDigest(int wave_id) {
        Call<MSeismSingelWaveResp> call = iMSeismAPI.fetchSingleMSeismWave(wave_id);
        call.enqueue(new Callback<MSeismSingelWaveResp>() {
            @Override
            public void onResponse(@NonNull Call<MSeismSingelWaveResp> call, @NonNull Response<MSeismSingelWaveResp> response) {
                if (response.isSuccessful() && response.body() != null) {
                    MSeismSingelWaveResp resp=response.body();
                    Log.d("respbody",resp.getPayload().getData().toString());

                    if (resp.getHttpCode() == 2000) {
                        EventBus.getDefault().post(resp);
                    }
                } else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<MSeismSingelWaveResp> call, @NonNull Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }


    public void fetchMSeismProductDeviceList(){
        Call<MSeismProductDeviceListResp> call = iMSeismAPI.fetchMSeismProductDeviceList(1);
        call.enqueue(new Callback<MSeismProductDeviceListResp>() {
            @Override
            public void onResponse(Call<MSeismProductDeviceListResp> call, Response<MSeismProductDeviceListResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismProductDeviceListResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<MSeismProductDeviceListResp> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }

    public void fetchMSeismHistoryAlertList(){
        Call<MSeismAlertListResp> call = iMSeismAPI.fetchHistoryAlertList();
        call.enqueue(new Callback<MSeismAlertListResp>() {
            @Override
            public void onResponse(Call<MSeismAlertListResp> call, Response<MSeismAlertListResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismAlertListResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<MSeismAlertListResp> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }

    public void fetchMSeismSignalLiveness(String productName, String deviceName,
                                          String start, String end){
        Call<MSeismLivenessDisplayResp> call = iMSeismAPI.fetchMSeismSignalLiveness(productName, deviceName, start.concat(".000-000"), end.concat(".000-000"), 60);
        call.enqueue(new Callback<MSeismLivenessDisplayResp>() {
            @Override
            public void onResponse(Call<MSeismLivenessDisplayResp> call, Response<MSeismLivenessDisplayResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismLivenessDisplayResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        Log.d(TAG,"size:" + resp.getPayload().getActivities().size());
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<MSeismLivenessDisplayResp> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }

    public void fetchMSeismSignalCountRate(String productName, String deviceName,
                                          String start, String end){

        Call<MSeismCountRateDisplayResp> call = iMSeismAPI.fetchMSeismSignalCountRate(productName, deviceName, start.concat(".000-000"), end.concat(".000-000"), 60);
        call.enqueue(new Callback<MSeismCountRateDisplayResp>() {
            @Override
            public void onResponse(Call<MSeismCountRateDisplayResp> call, Response<MSeismCountRateDisplayResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismCountRateDisplayResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<MSeismCountRateDisplayResp> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }


    public void  fetchSinoseismSignalCountRockCrackEnergy(String productName, int total_day){
        Call<MSeismRockCrackEnergyDisplayResp> call = iMSeismAPI.fetchMSeismSignalCountRockCrackEnergy(productName, total_day);
        call.enqueue(new Callback<MSeismRockCrackEnergyDisplayResp>() {
            @Override
            public void onResponse(Call<MSeismRockCrackEnergyDisplayResp> call, Response<MSeismRockCrackEnergyDisplayResp> response) {
                if (response.isSuccessful() && response.body() != null){
                    MSeismRockCrackEnergyDisplayResp resp = response.body();
                    if (resp.getHttpCode() == 2000){
                        EventBus.getDefault().post(resp);
                    }else {
                        Log.d(TAG, "Error Code:" + resp.getHttpCode() + ", Error Message:" + resp.getHttpText());
                    }
                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<MSeismRockCrackEnergyDisplayResp> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }



}
