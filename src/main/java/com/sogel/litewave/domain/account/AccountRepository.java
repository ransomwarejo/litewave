package com.sogel.litewave.domain.account;

import java.util.Optional;

import com.sogel.litewave.domain.account.vo.AccountId;

public interface AccountRepository {

    void save(Account account);
    Optional<Account> getById(AccountId id);
} 
