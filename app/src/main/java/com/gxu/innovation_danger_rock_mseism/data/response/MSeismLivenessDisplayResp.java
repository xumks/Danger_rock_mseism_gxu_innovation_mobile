package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismLivenessDisplay;

public class MSeismLivenessDisplayResp extends BaseResponse{

    private MSeismLivenessDisplay payload;

    public MSeismLivenessDisplay getPayload() {
        return payload;
    }

    public void setPayload(MSeismLivenessDisplay payload) {
        this.payload = payload;
    }
}
