package com.gxu.innovation_danger_rock_mseism.data.response;

public class TokenResp extends BaseResponse{

    private String token;

    public String getPayload() {
        return token;
    }

    public void setPayload(String token) {
        this.token = token;
    }
}
