package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismProductDeviceList;

public class MSeismProductDeviceListResp extends BaseResponse {

    private MSeismProductDeviceList payload;

    public MSeismProductDeviceList getPayload() {
        return payload;
    }

    public void setPayload(MSeismProductDeviceList payload) {
        this.payload = payload;
    }
}
