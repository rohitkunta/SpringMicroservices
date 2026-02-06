package com.rohitkunta.requests;

public class JwtAuthResponse {

    /** JWT access token for authenticated requests */
    private final String jwtToken;

    public JwtAuthResponse ( final String jwtToken ) {
        this.jwtToken = jwtToken;
    }

    public String getJwt () {
        return jwtToken;
    }

}
