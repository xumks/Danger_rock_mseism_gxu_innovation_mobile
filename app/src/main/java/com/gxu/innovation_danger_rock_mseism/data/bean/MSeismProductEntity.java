package com.gxu.innovation_danger_rock_mseism.data.bean;

import java.util.List;

public class MSeismProductEntity {

    private int id;
    private String name;
    private String description;
    private String create_time;
    private String product_key;
    private List<MSeismDeviceDisplay> devices;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }

    public String getProduct_key() {
        return product_key;
    }

    public void setProduct_key(String product_key) {
        this.product_key = product_key;
    }

    public List<MSeismDeviceDisplay> getDevices() {
        return devices;
    }

    public void setDevices(List<MSeismDeviceDisplay> devices) {
        this.devices = devices;
    }
}
