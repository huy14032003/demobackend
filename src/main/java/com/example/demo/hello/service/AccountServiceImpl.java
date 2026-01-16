package com.example.demo.hello.service;

import com.example.demo.hello.dto.AccountDTO;
import com.example.demo.hello.dto.CreateAccountRequest;
import com.example.demo.hello.entity.Account;
import com.example.demo.hello.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<AccountDTO> getAllAccount() {
        return accountRepository.findAll().stream().map(AccountDTO::fromEntity).toList();
    }

    @Override
    public AccountDTO createAccount(CreateAccountRequest req) {
        Account account = new Account(req.getIdUser(), req.getUserName(), req.getPassWord());
        Account saveAccount = accountRepository.save(account);
        return AccountDTO.fromEntity(saveAccount);
    }
}
