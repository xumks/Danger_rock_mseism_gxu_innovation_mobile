package com.gxu.innovation_danger_rock_mseism.data.bean;

public class MSeismWaveDigest {

    private int id;
    private String product_name;
    private String device_name;
    private String p_arrived_timestamp;
    private String s_arrived_timestamp;
    private String receive_time;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getDevice_name() {
        return device_name;
    }

    public void setDevice_name(String device_name) {
        this.device_name = device_name;
    }

    public String getP_arrived_timestamp() {
        return p_arrived_timestamp;
    }

    public void setP_arrived_timestamp(String p_arrived_timestamp) {
        this.p_arrived_timestamp = p_arrived_timestamp;
    }

    public String getS_arrived_timestamp() {
        return s_arrived_timestamp;
    }

    public void setS_arrived_timestamp(String s_arrived_timestamp) {
        this.s_arrived_timestamp = s_arrived_timestamp;
    }

    public String getReceive_time() {
        return receive_time;
    }

    public void setReceive_time(String receive_time) {
        this.receive_time = receive_time;
    }
}
