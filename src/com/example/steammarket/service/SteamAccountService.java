package com.example.steammarket.service;

import com.example.steammarket.model.AccountStatus;
import com.example.steammarket.model.SteamAccount;
import com.example.steammarket.repository.SteamAccountRepository;
import com.example.steammarket.repository.UserRepository;

import java.math.BigDecimal;
import java.util.List;

public class SteamAccountService {

    private final SteamAccountRepository accountRepository;
    private final UserRepository userRepository;

    public SteamAccountService(SteamAccountRepository accountRepository,
                               UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public SteamAccount create(Long sellerId, String title, String login, String password,
                               BigDecimal price, int gamesCount, boolean hasCs2) {
        if (title == null || title.isBlank()) {
            throw new RuntimeException("Название обязательно");
        }
        if (price == null || price.signum() <= 0) {
            throw new RuntimeException("Цена должна быть больше нуля");
        }
        userRepository.findById(sellerId)
                .orElseThrow(() -> new RuntimeException("Продавец " + sellerId + " не найден"));

        SteamAccount account = new SteamAccount();
        account.setSellerId(sellerId);
        account.setTitle(title);
        account.setLogin(login);
        account.setPassword(password);
        account.setPrice(price);
        account.setGamesCount(gamesCount);
        account.setHasCs2(hasCs2);
        account.setStatus(AccountStatus.AVAILABLE);
        return accountRepository.save(account);
    }

    public SteamAccount getById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Аккаунт " + id + " не найден"));
    }

    public List<SteamAccount> getAvailable() {
        return accountRepository.findByStatus(AccountStatus.AVAILABLE);
    }

    public List<SteamAccount> getAll() {
        return accountRepository.findAll();
    }
}