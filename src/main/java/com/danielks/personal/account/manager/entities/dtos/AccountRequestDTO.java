package com.danielks.personal.account.manager.entities.dtos;

public record AccountRequestDTO(
        String name,
        BigDecimal value,
        LocalDate dueDate,
        AccountStatus status,
        AccountType type,
        LocalDate payDate
) {}