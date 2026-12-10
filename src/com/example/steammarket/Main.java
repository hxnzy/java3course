package com.example.steammarket;

import com.example.steammarket.controller.ConsoleController;
import com.example.steammarket.repository.InMemoryOrderRepository;
import com.example.steammarket.repository.InMemorySteamAccountRepository;
import com.example.steammarket.repository.InMemoryUserRepository;
import com.example.steammarket.repository.OrderRepository;
import com.example.steammarket.repository.SteamAccountRepository;
import com.example.steammarket.repository.UserRepository;
import com.example.steammarket.service.PurchaseService;
import com.example.steammarket.service.SteamAccountService;
import com.example.steammarket.service.UserService;

public class Main {
    public static void main(String[] args) {
        // для 1 атты
        UserRepository userRepository = new InMemoryUserRepository();
        SteamAccountRepository accountRepository = new InMemorySteamAccountRepository();
        OrderRepository orderRepository = new InMemoryOrderRepository();

        UserService userService = new UserService(userRepository);
        SteamAccountService accountService = new SteamAccountService(accountRepository, userRepository);
        PurchaseService purchaseService = new PurchaseService(userRepository, accountRepository, orderRepository);

        new ConsoleController(userService, accountService, purchaseService).run();
    }
}