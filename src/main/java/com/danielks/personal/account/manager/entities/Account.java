package com.danielks.personal.account.manager.entities;

import com.danielks.personal.account.manager.entities.enums.AccountStatus;
import com.danielks.personal.account.manager.entities.enums.AccountType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
public class Account {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;

    private BigDecimal value;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private AccountStatus status;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    private LocalDate payDate;

    public Account() {
    }

    public Account(String name, BigDecimal value, LocalDate dueDate, AccountStatus status, AccountType type, LocalDate payDate) {
        this.name = name;
        this.value = value;
        this.dueDate = dueDate;
        this.status = status;
        this.type = type;
        this.payDate = payDate;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getValue() {
        return value;
    }

    public void setValue(BigDecimal value) {
        this.value = value;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public AccountStatus getStatus() {
        return status;
    }

    public void setStatus(AccountStatus status) {
        this.status = status;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }

    public LocalDate getPayDate() {
        return payDate;
    }

    public void setPayDate(LocalDate payDate) {
        this.payDate = payDate;
    }
}