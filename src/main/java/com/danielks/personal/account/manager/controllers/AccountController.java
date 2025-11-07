package com.danielks.personal.account.manager.controllers;

import com.danielks.personal.account.manager.entities.dtos.AccountRequestDTO;
import com.danielks.personal.account.manager.entities.dtos.AccountResponseDTO;
import com.danielks.personal.account.manager.services.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    public AccountResponseDTO create(@RequestBody AccountRequestDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public List<AccountResponseDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public AccountResponseDTO findById(@PathVariable UUID id) {
        return service.findById(id);
    }
}