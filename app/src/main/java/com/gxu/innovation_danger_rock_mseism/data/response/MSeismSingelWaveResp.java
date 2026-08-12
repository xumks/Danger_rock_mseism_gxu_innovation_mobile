package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.SingleMSeismWaveEntity;

public class MSeismSingelWaveResp extends BaseResponse{

    private SingleMSeismWaveEntity payload;

    public SingleMSeismWaveEntity  getPayload() {
        return payload;
    }

    public void setPayload(SingleMSeismWaveEntity  payload) {
        this.payload = payload;
    }
}
