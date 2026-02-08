package com.learning.common.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constants {
    public static final byte API_RESULT_SUCCESS=1;
    public static final String AUTH_HEADER="Authorization";
    public static final String USER_ID = "userId";
    public static final String PHONE_NUMBER = "phoneNumber";
    public static final String COUNTRY = "country";
    public static final String CITY = "city";
    public static final String EMAIL = "email";
    public static final String USER_TYPE = "userType";

    public static final String API_ACCESS_KEY = "x-api-key";
    public static final String ACCESS_TOKEN = "access-token";

    public static final String OPEN_API_URL = "/openapi/content/**";
    public static final String AUTH_LOGIN = "/auth/login/**";
    public static final String AUTH_AUTO_LOGIN = "/auth/login/auto/v1/**";
    public static final String AUTH_LOGOUT = "/auth/logout";

    public static final String PARTICIPANT_API_URL = "/user/participant/v1/**";
    public static final String INSTRUCTOR_API_URL = "/user/instructor/v1/**";

	public static final String IST_TIME_ZONE = "Asia/Kolkata";
}
