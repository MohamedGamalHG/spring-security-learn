package com.mg.demo_security.util;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class DummyUser implements UserDetails {

    private String username;

    public DummyUser() {}
    public DummyUser(String username, String password) {
        this.username = username;
        this.password = password;
    }

    private String password;
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of( () -> "READ" );
//        return List.of( this::getAuthority );
    }

    private String getAuthority(){
        return "ROLE_USER";
    }

    @Override
    public @Nullable String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    public  DummyUser Username(String username) {
        this.username = username;
        return this;
    }
    public  DummyUser Password(String password) {
        this.password = password;
        return this;
    }

    public UserDetails build(){
        return new DummyUser(this.username, this.password);
    }

}
