package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismCountRateDisplay;

public class MSeismCountRateDisplayResp extends BaseResponse{

    private MSeismCountRateDisplay payload;

    public MSeismCountRateDisplay getPayload() {
        return payload;
    }

    public void setPayload(MSeismCountRateDisplay payload) {
        this.payload = payload;
    }
}
