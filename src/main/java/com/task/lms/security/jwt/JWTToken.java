package com.task.lms.security.jwt;

import com.task.lms.model.entity.Users;
import lombok.Data;

/**
 * Object to return as body in JWT Authentication.
 */

@Data
public class JWTToken {
    private String token;
    private Users user;

    public JWTToken(String token, Users user) {
        this.token = token;
        this.user = user;
    }


}
