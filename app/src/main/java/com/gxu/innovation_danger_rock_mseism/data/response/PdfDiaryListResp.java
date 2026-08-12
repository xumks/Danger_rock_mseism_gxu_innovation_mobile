package com.gxu.innovation_danger_rock_mseism.data.response;

import com.gxu.innovation_danger_rock_mseism.data.bean.PdfDiaryList;

public class PdfDiaryListResp extends BaseResponse{

    private PdfDiaryList payload;

    public PdfDiaryList getPayload() {
        return payload;
    }

    public void setPayload(PdfDiaryList payload) {
        this.payload = payload;
    }
}
