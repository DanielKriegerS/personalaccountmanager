package com.danielks.personal.account.manager.entities.dtos;

import com.danielks.personal.account.manager.entities.enums.AccountStatus;
import com.danielks.personal.account.manager.entities.enums.AccountType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record AccountResponseDTO(
        UUID id,
        String name,
        BigDecimal value,
        LocalDate dueDate,
        AccountStatus status,
        AccountType type,
        LocalDate payDate
) {}