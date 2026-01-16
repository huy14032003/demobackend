package com.example.demo.hello.repository;

import com.example.demo.hello.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
