package com.example.steammarket.service;

import com.example.steammarket.model.AccountStatus;
import com.example.steammarket.model.Order;
import com.example.steammarket.model.OrderStatus;
import com.example.steammarket.model.SteamAccount;
import com.example.steammarket.model.User;
import com.example.steammarket.repository.OrderRepository;
import com.example.steammarket.repository.SteamAccountRepository;
import com.example.steammarket.repository.UserRepository;

import java.util.List;

public class PurchaseService {

    private final UserRepository userRepository;
    private final SteamAccountRepository accountRepository;
    private final OrderRepository orderRepository;

    public PurchaseService(UserRepository userRepository,
                           SteamAccountRepository accountRepository,
                           OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.orderRepository = orderRepository;
    }

    public Order purchase(Long buyerId, Long accountId) {
        User buyer = userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Покупатель " + buyerId + " не найден"));
        SteamAccount account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Аккаунт " + accountId + " не найден"));

        if (account.getStatus() != AccountStatus.AVAILABLE) {
            throw new RuntimeException("Аккаунт уже недоступен для покупки");
        }
        if (buyer.getBalance().compareTo(account.getPrice()) < 0) {
            throw new RuntimeException("Недостаточно средств");
        }

        buyer.setBalance(buyer.getBalance().subtract(account.getPrice()));
        userRepository.update(buyer);

        account.setStatus(AccountStatus.SOLD);
        accountRepository.update(account);

        Order order = new Order();
        order.setBuyerId(buyerId);
        order.setAccountId(accountId);
        order.setAmount(account.getPrice());
        order.setStatus(OrderStatus.COMPLETED);
        return orderRepository.save(order);
    }

    public List<Order> getUserOrders(Long buyerId) {
        userRepository.findById(buyerId)
                .orElseThrow(() -> new RuntimeException("Покупатель " + buyerId + " не найден"));
        return orderRepository.findByBuyerId(buyerId);
    }
}