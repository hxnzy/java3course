package com.example.steammarket.repository;

import com.example.steammarket.model.AccountStatus;
import com.example.steammarket.model.SteamAccount;

import java.util.List;
import java.util.Optional;

public interface SteamAccountRepository {
    SteamAccount save(SteamAccount account);
    Optional<SteamAccount> findById(Long id);
    List<SteamAccount> findAll();
    List<SteamAccount> findByStatus(AccountStatus status);
    List<SteamAccount> findBySellerId(Long sellerId);
    void update(SteamAccount account);
    void deleteById(Long id);
}