package com.gxu.innovation_danger_rock_mseism.data.bean;

public class MSeismAlertEntity {

    private int id;
    private String product_name;
    private String device_name;
    private int device_id;
    private float count_rate;   //计数率
    private int wave_count;     //活跃度
    private long timestamp;
    private int level;          //危险等级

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

    public int getDevice_id() {
        return device_id;
    }

    public void setDevice_id(int device_id) {
        this.device_id = device_id;
    }

    public float getCount_rate() {
        return count_rate;
    }

    public void setCount_rate(float count_rate) {
        this.count_rate = count_rate;
    }

    public int getWave_count() {
        return wave_count;
    }

    public void setWave_count(int wave_count) {
        this.wave_count = wave_count;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
}
