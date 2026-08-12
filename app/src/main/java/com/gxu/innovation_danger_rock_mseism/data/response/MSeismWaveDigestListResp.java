package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismWaveDigestList;

public class MSeismWaveDigestListResp extends BaseResponse{

    private MSeismWaveDigestList payload;

    public MSeismWaveDigestList getPayload() {
        return payload;
    }

    public void setPayload(MSeismWaveDigestList payload) {
        this.payload = payload;
    }
}
