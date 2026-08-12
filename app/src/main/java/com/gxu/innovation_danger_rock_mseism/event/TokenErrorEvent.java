package com.gxu.innovation_danger_rock_mseism.event;

public class TokenErrorEvent {

    public static final int ERROR_TYPE_NOT_EXISTED = 1;
    public static final int ERROR_TYPE_EXPIRED = 2;

    private int code;

    public TokenErrorEvent(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }
}
