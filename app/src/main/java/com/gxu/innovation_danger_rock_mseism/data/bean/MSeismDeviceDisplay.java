package com.gxu.innovation_danger_rock_mseism.data.bean;

public class MSeismDeviceDisplay extends MSeismDeviceEntity {

    private String product_name;

    private String idleTime;

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getIdleTime() {
        return idleTime;
    }

    public void setIdleTime(String idleTime) {
        this.idleTime = idleTime;
    }

    @Override
    public String toString() {
        return "MSeismDeviceDisplay{" +
                "product_name='" + product_name + '\'' +
                ", IdleTime=" + idleTime +
                ", State="+this.getState()+
                '}';
    }
}
