package com.danielks.personal.account.manager.repositories;

import com.danielks.personal.account.manager.entities.Account;
import com.danielks.personal.account.manager.entities.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {
    List<Account> findByType(AccountType type);
}