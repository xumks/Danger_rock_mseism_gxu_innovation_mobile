package com.gxu.innovation_danger_rock_mseism.event;

import com.gxu.innovation_danger_rock_mseism.data.bean.MSeismAlertEntity;

public class MSeismAlertEvent {

    private MSeismAlertEntity entity;

    public MSeismAlertEvent(MSeismAlertEntity entity) {
        this.entity = entity;
    }

    public MSeismAlertEntity getEntity() {
        return entity;
    }

    public void setEntity(MSeismAlertEntity entity) {
        this.entity = entity;
    }
}
