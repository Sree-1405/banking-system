package com.banking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import com.banking_system.dto.TransferRequest;
import com.banking_system.dto.AmountRequest;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.banking_system.entity.Account;
import com.banking_system.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return service.createAccount(account);
    }
    @GetMapping
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }
    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {
        return service.getAccountById(id);
    }
    @PutMapping("/{id}")
    public Account updateAccount(
            @PathVariable Long id,
            @RequestBody Account account) {

        return service.updateAccount(id, account);
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {

        service.deleteAccount(id);

        return "Account deleted successfully";
    }
    @PostMapping("/{id}/deposit")
    public Account deposit(
            @PathVariable Long id,
            @RequestBody AmountRequest request) {

        return service.deposit(
                id,
                request.getAmount());
    }
    @PostMapping("/{id}/withdraw")
    public Account withdraw(
            @PathVariable Long id,
            @RequestBody AmountRequest request) {

        return service.withdraw(id, request.getAmount());
    }
    @PostMapping("/transfer")
    public String transfer(
            @RequestBody TransferRequest request) {

        return service.transfer(
                request.getFromAccountId(),
                request.getToAccountId(),
                request.getAmount());
    }

}