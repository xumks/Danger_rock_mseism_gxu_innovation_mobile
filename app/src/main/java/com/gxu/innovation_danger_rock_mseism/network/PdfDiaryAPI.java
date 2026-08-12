package com.gxu.innovation_danger_rock_mseism.network;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
    import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

public interface PdfDiaryAPI {
    @GET("/api/home/resource/download")
    Call<ResponseBody> getPdfFile(@Query("fid") int fid);

    @GET("/api/home/resource/list")
    Call<ResponseBody> getPdfList();

    @Multipart
    @POST("/api/home/resource/upload/file")
    Call<ResponseBody> uploadPdf(@Part MultipartBody.Part body);


    @POST("/api/home/resource/upload/form")
    Call<ResponseBody> uploadForm(@Body RequestBody request);

}
