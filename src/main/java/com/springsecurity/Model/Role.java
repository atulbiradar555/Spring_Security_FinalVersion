package com.springsecurity.Model;

import org.springframework.security.core.GrantedAuthority;

public enum Role {

    CONSUMER,ROLE
}

class RoleGrantedAuthority implements GrantedAuthority {

    String role;


    @Override
    public String getAuthority() {
        return this.role;
    }

    public RoleGrantedAuthority(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
