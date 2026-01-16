package com.example.demo.user.dto;

import com.example.demo.user.entity.User;

public class UserDTO {
    private Long id;
    private String userName;
    private String email;

    public UserDTO() {
    }

    public UserDTO(Long id, String userName, String email) {
        this.id = id;
        this.userName = userName;
        this.email = email;
    }

    public static UserDTO fromEntity(User user) {
        return new UserDTO(user.getId(), user.getUserName(), user.getEmail());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
