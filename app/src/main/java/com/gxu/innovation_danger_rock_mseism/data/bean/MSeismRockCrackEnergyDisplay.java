package com.gxu.innovation_danger_rock_mseism.data.bean;

import java.util.List;

public class MSeismRockCrackEnergyDisplay {



    public List<Float> getRockcrackenergy() {
        return rockcrackenergy;
    }

    public void setRockcrackenergy(List<Float> rockcrackenergy) {
        this.rockcrackenergy = rockcrackenergy;
    }

    private List<Float>rockcrackenergy;
    private List<String> timeslots;


    public List<String> getTimeslots() {
        return timeslots;
    }

    public void setTimeslots(List<String> timeslots) {
        this.timeslots = timeslots;
    }
}
