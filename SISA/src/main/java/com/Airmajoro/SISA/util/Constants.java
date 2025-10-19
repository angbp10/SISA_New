package com.Airmajoro.SISA.util;

public class Constants {

    public static final String APP_NAME = "AIRMAJORO";
    public static final String APP_VERSION = "1.0.0";

    public static final String API_PREFIX = "/api";
    public static final String AUTH_PREFIX = "/api/auth";

    public static final int MAX_LOGIN_ATTEMPTS = 5;
    public static final long SESSION_TIMEOUT = 1800000; // 30 minutos

    public static final String SUCCESS = "SUCCESS";
    public static final String ERROR = "ERROR";
    public static final String WARNING = "WARNING";

    private Constants() {
        // Prevent instantiation
    }
}