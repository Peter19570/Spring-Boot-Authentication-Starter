package com.example.authstarter.features.auth.constants;

import java.time.Duration;

public final class JwtConstants {

    private JwtConstants() {}

    public static final String EMAIL = "email";

    public static final String TOKEN_TYPE = "type";

    public static final String ACCESS_VALUE = "at";

    public static final String REFRESH_VALUE = "rt";

    public static final String TOKEN_PREFIX = "Bearer ";

    public static final String GRANTED_AUTHORITIES = "roles";

    public static final String OPTIONS_HTTP_METHOD = "OPTIONS";

    public static final Duration REFRESH_GRACE = Duration.ofSeconds(10);

    /** Request attribute read by RestSecurityHandlers to explain a 401. */
    public static final String AUTH_ERROR_ATTRIBUTE = "auth.error";

}
