package com.task.lms.security;

import java.util.HashMap;

public class SecurityConstants {

    private SecurityConstants() {
    }

    public static final HashMap JWT_TOKENS = new HashMap();
    public static final String AUTHORIZATION_HEADER = "Authorization";
    public static final String AUTHORITIES_KEY = "auth";
}
