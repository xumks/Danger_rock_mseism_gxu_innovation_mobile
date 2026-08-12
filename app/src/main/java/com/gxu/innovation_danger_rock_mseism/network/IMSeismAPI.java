package com.gxu.innovation_danger_rock_mseism.network;

import com.gxu.innovation_danger_rock_mseism.data.response.MSeismAlertListResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismCountRateDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismLivenessDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismProductDeviceListResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismRockCrackEnergyDisplayResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismSingelWaveResp;
import com.gxu.innovation_danger_rock_mseism.data.response.MSeismWaveDigestListResp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface IMSeismAPI {

    @GET("/api/home/mseism/wave")
    Call<MSeismWaveDigestListResp> fetchMSeismWaveDigestList(@Query("product_name")String productName,
                                                             @Query("device_name")String deviceName,
                                                             @Query("start")String start,
                                                             @Query("end")String end,
                                                             @Query("offset")int offset,
                                                             @Query("size")int size);

    @GET("/api/home/mseism/product_device_list")
    Call<MSeismProductDeviceListResp> fetchMSeismProductDeviceList(@Query("project_id")int  project_id);

    @GET("/api/home/mseism/history_alert")
    Call<MSeismAlertListResp> fetchHistoryAlertList();

    @GET("/api/home/mseism/wave/single")
    Call<MSeismSingelWaveResp> fetchSingleMSeismWave(@Query("wave_id")int wave_id);

    @GET("/api/home/mseism/activity")
    Call<MSeismLivenessDisplayResp> fetchMSeismSignalLiveness(@Query("product_name")String productName,
                                                              @Query("device_name")String deviceName,
                                                              @Query("start")String start,
                                                              @Query("end")String end,
                                                              @Query("interval")int interval);

    @GET("/api/home/mseism/countrate")
    Call<MSeismCountRateDisplayResp> fetchMSeismSignalCountRate(@Query("product_name")String productName,
                                                                @Query("device_name")String deviceName,
                                                                @Query("start")String start,
                                                                @Query("end")String end,
                                                                @Query("interval")int interval);

    @GET("/api/home/mseism/countRockCrackEnergy")
    Call<MSeismRockCrackEnergyDisplayResp> fetchMSeismSignalCountRockCrackEnergy(@Query("product_name")String productName,
                                                                                 @Query("total_day")int total_day);


}
