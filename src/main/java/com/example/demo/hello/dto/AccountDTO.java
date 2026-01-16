package com.example.demo.hello.dto;

import com.example.demo.hello.entity.Account;

public class AccountDTO {

    private int id;
    private int idUser;
    private String userName;

    public AccountDTO() {
    }

    public AccountDTO(int id, int idUser, String userName) {
        this.id = id;
        this.idUser = idUser;
        this.userName = userName;
    }

    public static AccountDTO fromEntity(Account account) {
        return new AccountDTO(
                account.getId(),
                account.getIdUser(),
                account.getUserName());
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}
