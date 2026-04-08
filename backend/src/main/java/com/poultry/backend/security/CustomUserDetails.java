package com.poultry.backend.security;

import com.poultry.backend.entity.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collections;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    @Override
    public String getUsername() {
        return user.getPhone();
    }

    @Override
    public String getPassword() {
        return user.getPasswordHash();
    }

    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }

    @Override
    public java.util.Collection getAuthorities() {
        return Collections.emptyList();
    }
}