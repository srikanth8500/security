package com.example.security.dto;


public class UserDTO {

    private String name;
    private String password;
    private String roles;

    public UserDTO() {
    }

    public UserDTO(String name, String roles, String password) {
        this.name = name;
        this.roles = roles;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRoles() {
        return roles;
    }

    public void setRoles(String roles) {
        this.roles = roles;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}