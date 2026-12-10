package com.example.steammarket.repository;

import com.example.steammarket.model.AccountStatus;
import com.example.steammarket.model.SteamAccount;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class InMemorySteamAccountRepository implements SteamAccountRepository {

    private final Map<Long, SteamAccount> storage = new ConcurrentHashMap<>();
    private final AtomicLong idSeq = new AtomicLong(1);

    @Override
    public SteamAccount save(SteamAccount account) {
        if (account.getId() == null) {
            account.setId(idSeq.getAndIncrement());
        }
        if (account.getCreatedAt() == null) {
            account.setCreatedAt(LocalDateTime.now());
        }
        if (account.getStatus() == null) {
            account.setStatus(AccountStatus.AVAILABLE);
        }
        storage.put(account.getId(), account);
        return account;
    }

    @Override
    public Optional<SteamAccount> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<SteamAccount> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public List<SteamAccount> findByStatus(AccountStatus status) {
        return storage.values().stream()
                .filter(a -> a.getStatus() == status)
                .toList();
    }

    @Override
    public List<SteamAccount> findBySellerId(Long sellerId) {
        return storage.values().stream()
                .filter(a -> sellerId.equals(a.getSellerId()))
                .toList();
    }

    @Override
    public void update(SteamAccount account) {
        storage.put(account.getId(), account);
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }
}