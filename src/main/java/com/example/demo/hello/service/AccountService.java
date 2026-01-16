package com.example.demo.hello.service;

import com.example.demo.hello.dto.AccountDTO;
import com.example.demo.hello.dto.CreateAccountRequest;

import java.util.List;

public interface AccountService {

    List<AccountDTO> getAllAccount();

    AccountDTO createAccount(CreateAccountRequest req);
}
