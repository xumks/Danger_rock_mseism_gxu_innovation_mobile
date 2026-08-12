package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismAlertList;

public class MSeismAlertListResp extends BaseResponse {
    private MSeismAlertList payload;

    public MSeismAlertList getPayload() {
        return payload;
    }

    public void setPayload(MSeismAlertList payload) {
        this.payload = payload;
    }
}
