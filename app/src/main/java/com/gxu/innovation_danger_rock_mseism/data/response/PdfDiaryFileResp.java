package com.gxu.innovation_danger_rock_mseism.data.response;

import java.io.File;

public class PdfDiaryFileResp extends BaseResponse{

    private File payload;

    public File getPayload() {
        return payload;
    }

    public void setPayload(File payload) {
        this.payload = payload;
    }
}
