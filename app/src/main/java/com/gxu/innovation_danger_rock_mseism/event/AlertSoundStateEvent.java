package com.gxu.innovation_danger_rock_mseism.event;

public class AlertSoundStateEvent {

    private int level;
    private boolean start;

    public AlertSoundStateEvent(int level, boolean start) {
        this.level = level;
        this.start = start;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean isStart() {
        return start;
    }

    public void setStart(boolean start) {
        this.start = start;
    }
}
