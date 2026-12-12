package com.banking_system.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.banking_system.entity.Account;
import com.banking_system.repository.AccountRepository;
import org.springframework.transaction.annotation.Transactional;
@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    public Account createAccount(Account account) {
        return repository.save(account);
    }
    public List<Account> getAllAccounts() {
        return repository.findAll();
    }
    public Account getAccountById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public Account updateAccount(Long id, Account account) {

        Account existingAccount = repository.findById(id).orElse(null);

        if(existingAccount != null) {

            existingAccount.setAccountHolderName(account.getAccountHolderName());

            existingAccount.setBalance(account.getBalance());

            return repository.save(existingAccount);
        }

        return null;
    }
    public void deleteAccount(Long id) {
        repository.deleteById(id);
    }
    public Account deposit(Long id, double amount) {

        Account account =
                repository.findById(id).orElse(null);

        if (account != null) {

            account.setBalance(
                    account.getBalance() + amount);

            return repository.save(account);
        }

        return null;
    }
    public Account withdraw(Long id, double amount) {

        Account account = repository.findById(id).orElse(null);

        if (account != null && account.getBalance() >= amount) {

            account.setBalance(account.getBalance() - amount);

            return repository.save(account);
        }

        return null;
    }
    @Transactional
    public String transfer(Long fromId, Long toId, double amount) {

        Account fromAccount =
                repository.findById(fromId).orElse(null);

        Account toAccount =
                repository.findById(toId).orElse(null);

        if (fromAccount == null || toAccount == null) {
            return "Account not found";
        }

        if (fromAccount.getBalance() < amount) {
            return "Insufficient balance";
        }

        fromAccount.setBalance(
                fromAccount.getBalance() - amount);

        toAccount.setBalance(
                toAccount.getBalance() + amount);

        repository.save(fromAccount);
        repository.save(toAccount);

        return "Transfer successful";
    }
}