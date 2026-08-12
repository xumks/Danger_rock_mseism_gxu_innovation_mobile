package com.gxu.innovation_danger_rock_mseism.app;

public class ApplicationConstants {

    public static final class HttpCode{
        public static final int REQUEST_PASS = 2000;
        public static final int REQUEST_DENY = 4000;
    }

    public static final class HttpExceptionCode{
        public static final int LOGIN_FAILED = 4002;
        public static final int TOKEN_EXPIRED = 4007;
        public static final int UNKNOWN_ERROR = 4008;
        public static final int DATABASE_ERROR = 4001;
        public static final int ILLEGAL_ARGUMENT_ERROR = 4009;
    }
}
