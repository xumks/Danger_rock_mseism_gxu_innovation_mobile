package com.gxu.innovation_danger_rock_mseism.data.bean;

import java.util.List;

public class MSeismCountRateDisplay {

    private List<Float> rates;
    private List<String> timeslots;

    public List<Float> getRates() {
        return rates;
    }

    public void setRates(List<Float> rates) {
        this.rates = rates;
    }

    public List<String> getTimeslots() {
        return timeslots;
    }

    public void setTimeslots(List<String> timeslots) {
        this.timeslots = timeslots;
    }
}
