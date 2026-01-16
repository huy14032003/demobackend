package com.example.demo.hello.dto;

import jakarta.validation.constraints.*;


public class CreateAccountRequest {
    private int idUser;
    @NotBlank(message = "Username không được để trống")
    private String userName;

    @NotBlank(message = "Password không được để trống")
    @Pattern(regexp = "^(?=.*\\d).{6,}$", message = "Password phải có ít nhất 6 ký tự và 1 chữ số")
    private String passWord;

    public CreateAccountRequest(int idUser, String userName, String passWord) {
        this.idUser = idUser;
        this.userName = userName;
        this.passWord = passWord;
    }

    public CreateAccountRequest() {
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }
}
