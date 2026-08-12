package com.gxu.innovation_danger_rock_mseism.data.bean;

import java.util.List;

public class MSeismLivenessDisplay {

    private List<Integer> activities;
    private List<String> timeslots;

    public List<Integer> getActivities() {
        return activities;
    }

    public void setActivities(List<Integer> activities) {
        this.activities = activities;
    }

    public List<String> getTimeslots() {
        return timeslots;
    }

    public void setTimeslots(List<String> timeslots) {
        this.timeslots = timeslots;
    }
}
