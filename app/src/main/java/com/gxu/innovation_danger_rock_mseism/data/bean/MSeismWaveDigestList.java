package com.gxu.innovation_danger_rock_mseism.data.bean;

import java.util.List;

public class MSeismWaveDigestList {

    private int total;
    private List<MSeismWaveDigest> data;

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<MSeismWaveDigest> getData() {
        return data;
    }

    public void setData(List<MSeismWaveDigest> data) {
        this.data = data;
    }
}
