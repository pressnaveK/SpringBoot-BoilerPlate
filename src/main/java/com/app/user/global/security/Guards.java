package com.app.user.global.security;

import org.springframework.stereotype.Component;

@Component("guards")
public class Guards {
    public boolean isAdmin() {
        return JwtUtil.currentUser().isAdmin().equals(true);
    }
    public boolean type(String type) {
        return JwtUtil.currentUser().type().equals(type);
    }
}
