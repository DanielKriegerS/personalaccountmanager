package com.danielks.personal.account.manager.entities.mappers;

import com.danielks.personal.account.manager.entities.Account;
import com.danielks.personal.account.manager.entities.dtos.AccountRequestDTO;
import com.danielks.personal.account.manager.entities.dtos.AccountResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    Account toEntity(AccountRequestDTO dto);
    AccountResponseDTO toDTO(Account entity);
}
