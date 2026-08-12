package com.gxu.innovation_danger_rock_mseism.network;

import com.google.gson.Gson;
import com.gxu.innovation_danger_rock_mseism.app.ApplicationConstants;
import com.gxu.innovation_danger_rock_mseism.data.response.ExceptionResponse;
import com.gxu.innovation_danger_rock_mseism.event.TokenErrorEvent;
import com.gxu.innovation_danger_rock_mseism.model.UserModel;

import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class TokenRequestInterceptor implements Interceptor {

    private final String TAG = getClass().getSimpleName();
    private Gson mGson = new Gson();
    private final static String[] NOT_INTERCEPT_URL = new String[]{
            "/api/user/login",
            "/api/home/resource/download",
    };

    @Override
    public Response intercept(Chain chain) throws IOException {
        String url = chain.request().url().url().getPath();
        for (String excludedUrl: NOT_INTERCEPT_URL){
            if (url.equals(excludedUrl)){
                return chain.proceed(chain.request());
            }
        }

        String token = UserModel.getInstance().getToken();
        if (token == null || token.equals("")){
            //本地缓存中没有Token，
            EventBus.getDefault().post(new TokenErrorEvent(TokenErrorEvent.ERROR_TYPE_NOT_EXISTED));
            chain.call().cancel();
            return chain.proceed(chain.request());
        }

        //正常发起请求，获取响应
        Request request = chain.request();
        Response response = chain.proceed(request.newBuilder().header("token", token).build());
        String respString = new String(response.body().bytes());
        try {
            JSONObject jsonResp = new JSONObject(respString);
            int httpCode = jsonResp.getInt("httpCode");
            if (httpCode == ApplicationConstants.HttpCode.REQUEST_DENY){
                //服务器返回请求失败的信息
                String payload = jsonResp.getString("payload");
                ExceptionResponse exceptionResponse = mGson.fromJson(payload, ExceptionResponse.class);
                if (exceptionResponse.getExceptionCode() == ApplicationConstants.HttpExceptionCode.TOKEN_EXPIRED){
                    //Token过期
                    EventBus.getDefault().post(new TokenErrorEvent(TokenErrorEvent.ERROR_TYPE_EXPIRED));
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        MediaType mediaType = response.body().contentType();
        return response.newBuilder()
                .body(ResponseBody.create(mediaType, respString))
                .build();
    }
}
