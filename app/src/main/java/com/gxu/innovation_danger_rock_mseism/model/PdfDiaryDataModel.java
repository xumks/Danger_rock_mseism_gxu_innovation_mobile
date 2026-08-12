package com.gxu.innovation_danger_rock_mseism.model;



import android.util.Log;

import com.gxu.innovation_danger_rock_mseism.data.bean.PdfDiaryDisplay;
import com.gxu.innovation_danger_rock_mseism.data.bean.PdfDiaryList;
import com.gxu.innovation_danger_rock_mseism.data.request.UploadFormRequest;
import com.gxu.innovation_danger_rock_mseism.data.response.PdfDiaryFileResp;
import com.gxu.innovation_danger_rock_mseism.data.response.PdfDiaryListResp;
import com.gxu.innovation_danger_rock_mseism.network.PdfDiaryAPI;
import com.gxu.innovation_danger_rock_mseism.network.RetrofitManager;
import com.gxu.innovation_danger_rock_mseism.viewmodel.LoginViewModel;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PdfDiaryDataModel {

    private final String TAG = getClass().getSimpleName();
    private PdfDiaryAPI pdfDiaryAPI;
    LoginViewModel loginViewModel;

    private PdfDiaryDataModel(){
        pdfDiaryAPI= RetrofitManager.getRetrofit().create(PdfDiaryAPI.class);
    }


    public static PdfDiaryDataModel getInstance(){
        return PdfDiaryDataModelHolder.sInstance;
    }


    private static class PdfDiaryDataModelHolder{
        private static final PdfDiaryDataModel sInstance = new PdfDiaryDataModel();
    }

   public void uploadPdfFile(File file,String shorFileName,String fileDiscription)
   {
       UploadFormRequest uploadFormRequest = new UploadFormRequest();
       RequestBody fileRQ = RequestBody.create(MediaType.parse("file/*"), file);
       MultipartBody.Part part=MultipartBody.Part.createFormData("file", file.getName(), fileRQ);
       Call<ResponseBody> call = pdfDiaryAPI.uploadPdf(part);
       call.enqueue(new Callback<ResponseBody>() {
           @Override
           public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
               if (response.isSuccessful() && response.body() != null) {
                   try {
                       String result = response.body().string();
                       JSONObject rootObject = new JSONObject(result);
                       JSONObject payload=rootObject.getJSONObject("payload");
                       String filename=payload.getString("filename");
                       String filepath=payload.getString("filepath");
                       String fileOriginalName=payload.getString("fileOriginalName");
                       String fileDescription=fileDiscription;
                       String fileShortName=shorFileName;

                       //String token="HeidmGlqhpekTCvsb3u3H7IjqDMoOiuJ";




                       String token=UserModel.getInstance().getToken();
                       uploadFormRequest.setFilename(filename);
                       uploadFormRequest.setFilepath(filepath);
                       uploadFormRequest.setFileOriginalName(fileOriginalName);
                       uploadFormRequest.setFileDescription(fileDescription);
                       uploadFormRequest.setFileShortName(fileShortName);
                       uploadFormRequest.setToken(token);
                       uploadForm(uploadFormRequest);
                            } catch (IOException | JSONException e) {
                       e.printStackTrace();
                   }
               }
           else {
               Log.d(TAG, "response code:" + response.code());
           }
           }
           @Override
           public void onFailure(Call<ResponseBody> call, Throwable t) {
               Log.d(TAG, t.getLocalizedMessage());
           }
       });

   }




   public void uploadForm(UploadFormRequest request) {

       JSONObject object = new JSONObject();
       try {
           object.put("filename", request.getFilename());
           object.put("filepath", request.getFilepath());
           object.put("fileOriginalName", request.getFileOriginalName());
           object.put("fileDescription", request.getFileDescription());
           object.put("fileShortName", request.getFileShortName());
           object.put("token", request.getToken());

           Call<ResponseBody> call = pdfDiaryAPI.uploadForm
                   (RequestBody.create(MediaType.parse("application/json"),object.toString()));
           call.enqueue(new Callback<ResponseBody>() {
               @Override
               public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                   String result = null;
                   try {
                       result = response.body().string();
                       Log.d("testdata1", result);
                   } catch (IOException e) {
                       e.printStackTrace();
                   }
               }

               @Override
               public void onFailure(Call<ResponseBody> call, Throwable t) {
                   Log.d(TAG, t.getLocalizedMessage());
               }
           });

       } catch (JSONException e) {
           e.printStackTrace();
       }
   }

       public void fetchPdfDiaryList()
    {
        Call<ResponseBody> call = pdfDiaryAPI.getPdfList();
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful() && response.body() != null){
                    try {
                        String result = response.body().string();
                        JSONObject rootObject = new JSONObject(result);
                        JSONObject payload=rootObject.getJSONObject("payload");
                        JSONArray fileList=payload.getJSONArray("fileList");
                        PdfDiaryListResp pdfDiaryListResp=new PdfDiaryListResp();
                        PdfDiaryList pdfDiaryList=new PdfDiaryList();
                        List<PdfDiaryDisplay> tmp_fileList=new ArrayList<>();
                        for (int i = 0; i < fileList.length(); i++) {
                            JSONObject data1 = fileList.getJSONObject(i);
                            String original_name=data1.getString("fileOriginalName");
                            String fileShortName = data1.getString("fileShortName");
                            if (original_name.length()>4) {
                                String ispdf = original_name.substring(original_name.length() - 4);
                                if (ispdf.equals(".pdf")) {

                                    String uploaderNickname = data1.getString("uploaderNickname");
                                    String tmp_uploadTime = data1.getString("uploadTime");
                                    int fid = data1.getInt("fid");
                                    PdfDiaryDisplay tmp_pdf = new PdfDiaryDisplay();
                                    tmp_pdf.setPdfId(fid);
                                    tmp_pdf.setPdfName(fileShortName);
                                    String uploadtime=tmp_uploadTime.substring(0,4)+
                                            "."+tmp_uploadTime.substring(5,7)+
                                            "."+tmp_uploadTime.substring(8,10)+
                                            "."+tmp_uploadTime.substring(11,13)+
                                            "."+tmp_uploadTime.substring(14,16)+
                                            "."+tmp_uploadTime.substring(17,19);
                                    tmp_pdf.setuploadTime(uploadtime);
                                    tmp_pdf.setUploader(uploaderNickname);
                                    tmp_fileList.add(tmp_pdf);
                                    Log.d("ispdf", fileShortName + "是pdf");

                                } else
                                    Log.d("ispdf", fileShortName + "不是pdf");
                            }
                        }
                        pdfDiaryList.setData(tmp_fileList);
                        pdfDiaryListResp.setPayload(pdfDiaryList);
                        EventBus.getDefault().post(pdfDiaryListResp);
                    } catch (IOException | JSONException e) {
                        e.printStackTrace();
                    }

                }else {
                    Log.d(TAG, "response code:" + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.d(TAG, t.getLocalizedMessage());
            }
        });
    }

    public void writeResponseBodyToDisk(ResponseBody body,String filename) {

        //DownloadListener downloadListener;
        String PackageName="com.gxu.innovation";
        File pdfFile = new File("/storage/emulated/0/" +PackageName+"/"+ filename+".pdf");
        if (!pdfFile.exists()) {
            Log.d("download", "文件不存在，开始下载");
            try {
                InputStream is = body.byteStream();
                //获取文件总长度
                long totalLength = is.available();
                FileOutputStream fos = new FileOutputStream(pdfFile);
                BufferedInputStream bis = new BufferedInputStream(is);
                byte[] buffer = new byte[1024];
                int len;
                while ((len = bis.read(buffer)) != -1) {
                    fos.write(buffer, 0, len);

                    //此处进行更新操作
                    //len即可理解为已下载的字节数
                    //onLoading(len, totalLength);
                }
                Log.d("download", "下载文件成功" + pdfFile.getAbsolutePath());
                fos.flush();
                fos.close();
                bis.close();
                is.close();
                //此处就代表更新结束
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else{
            Log.d("download", "文件存在" );
        }
    }

    public void getpdffile(int fid,String pdfname) {
        Call<ResponseBody> call = pdfDiaryAPI.getPdfFile(fid);
        call.enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                writeResponseBodyToDisk(response.body(), pdfname);
                String PackageName="com.gxu.innovation";
                File tmp_file = new File("/storage/emulated/0/" +PackageName+"/"+ pdfname+".pdf");
                PdfDiaryFileResp pdfDiaryFileResp=new PdfDiaryFileResp();
                pdfDiaryFileResp.setPayload(tmp_file);
                EventBus.getDefault().post(pdfDiaryFileResp);
            }
            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                Log.d("cylog", "Error" + t.toString());
            }

        });
    }


}
