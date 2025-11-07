package com.danielks.personal.account.manager.services;

import com.danielks.personal.account.manager.entities.dtos.AccountRequestDTO;
import com.danielks.personal.account.manager.entities.dtos.AccountResponseDTO;
import com.danielks.personal.account.manager.entities.mappers.AccountMapper;
import com.danielks.personal.account.manager.repositories.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AccountService {

    private final AccountRepository repository;
    private final AccountMapper mapper;

    public AccountService(AccountRepository repository, AccountMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public AccountResponseDTO create(AccountRequestDTO dto) {
        return mapper.toDTO(repository.save(mapper.toEntity(dto)));
    }

    public List<AccountResponseDTO> findAll() {
        return repository.findAll().stream().map(mapper::toDTO).toList();
    }

    public AccountResponseDTO findById(UUID id) {
        return repository.findById(id).map(mapper::toDTO).orElseThrow();
    }

}