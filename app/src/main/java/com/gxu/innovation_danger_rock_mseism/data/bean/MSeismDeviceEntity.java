package com.gxu.innovation_danger_rock_mseism.data.bean;

public class MSeismDeviceEntity {
    private int id;
    private String name;
    private String product_key;
    private String secret;
    private int sample_length;
    private String location_human;
    private String location_gps;
    private String location_relative;
    private int state;
    private String create_time;
    private float low_threshold;
    private float high_threshold;
    private double wave_count;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProduct_key() {
        return product_key;
    }

    public void setProduct_key(String product_key) {
        this.product_key = product_key;
    }

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getLocation_human() {
        return location_human;
    }

    public void setLocation_human(String location_human) {
        this.location_human = location_human;
    }

    public String getLocation_gps() {
        return location_gps;
    }

    public void setLocation_gps(String location_gps) {
        this.location_gps = location_gps;
    }

    public String getLocation_relative() {
        return location_relative;
    }

    public void setLocation_relative(String location_relative) {
        this.location_relative = location_relative;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }

    public void setSample_length(int sample_length) {
        this.sample_length = sample_length;
    }

    public void setLow_threshold(float low_threshold) {
        this.low_threshold = low_threshold;
    }

    public void setHigh_threshold(float high_threshold) {
        this.high_threshold = high_threshold;
    }

    public void setWave_count(double wave_count) {
        this.wave_count = wave_count;
    }

    public int getSample_length() {
        return sample_length;
    }

    public float getLow_threshold() {
        return low_threshold;
    }

    public float getHigh_threshold() {
        return high_threshold;
    }

    public double getWave_count() {
        return wave_count;
    }
}
