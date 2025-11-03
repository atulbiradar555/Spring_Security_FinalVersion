package com.springsecurity.Model;


import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Entity
@Table(name = "USER11")
public class User11 implements UserDetails {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer user11Id;
    @Column(name = "USER11_NAME")
    private String user11Name;
    @Column(name = "USER11_PASSWORD")
    private String user11Password;


    @ElementCollection(targetClass = Role.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "user_role", joinColumns = @JoinColumn(name = "user11Id"))
    @Enumerated(EnumType.STRING)
    Set<Role> roles;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return roles.stream().map(role -> new RoleGrantedAuthority(role.name())).collect(Collectors.toList());

    }

    @Override
    public String getPassword() {
        return this.user11Password;
    }

    @Override
    public String getUsername() {
        return this.user11Name;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public User11(Integer user11Id, String user11Name, String user11Password, Set<Role> roles) {
        this.user11Id = user11Id;
        this.user11Name = user11Name;
        this.user11Password = user11Password;
        this.roles = roles;
    }

    public User11() {
    }

    public Integer getUser11Id() {
        return user11Id;
    }

    public void setUser11Id(Integer user11Id) {
        this.user11Id = user11Id;
    }

    public String getUser11Name() {
        return user11Name;
    }

    public void setUser11Name(String user11Name) {
        this.user11Name = user11Name;
    }

    public String getUser11Password() {
        return user11Password;
    }

    public void setUser11Password(String user11Password) {
        this.user11Password = user11Password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
