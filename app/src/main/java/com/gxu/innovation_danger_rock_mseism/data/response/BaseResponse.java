package com.gxu.innovation_danger_rock_mseism.data.response;

public class BaseResponse {

    private int httpCode;
    private String httpText;

    public int getHttpCode() {
        return httpCode;
    }

    public void setHttpCode(int httpCode) {
        this.httpCode = httpCode;
    }

    public String getHttpText() {
        return httpText;
    }

    public void setHttpText(String httpText) {
        this.httpText = httpText;
    }
}
