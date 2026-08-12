package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.LoginSuccessEntity;

public class LoginResponse extends BaseResponse {

    private LoginSuccessEntity payload;

    public LoginSuccessEntity getPayload() {
        return payload;
    }

    public void setPayload(LoginSuccessEntity payload) {
        this.payload = payload;
    }
}
