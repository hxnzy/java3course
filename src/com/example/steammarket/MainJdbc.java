package com.example.steammarket;

import com.example.steammarket.controller.ConsoleController;
import com.example.steammarket.repository.JdbcOrderRepository;
import com.example.steammarket.repository.JdbcSteamAccountRepository;
import com.example.steammarket.repository.JdbcUserRepository;
import com.example.steammarket.repository.OrderRepository;
import com.example.steammarket.repository.SteamAccountRepository;
import com.example.steammarket.repository.UserRepository;
import com.example.steammarket.service.PurchaseService;
import com.example.steammarket.service.SteamAccountService;
import com.example.steammarket.service.UserService;

public class MainJdbc {
    public static void main(String[] args) {
        // для 2 атты
        UserRepository userRepository = new JdbcUserRepository();
        SteamAccountRepository accountRepository = new JdbcSteamAccountRepository();
        OrderRepository orderRepository = new JdbcOrderRepository();

        UserService userService = new UserService(userRepository);
        SteamAccountService accountService = new SteamAccountService(accountRepository, userRepository);
        PurchaseService purchaseService = new PurchaseService(userRepository, accountRepository, orderRepository);

        new ConsoleController(userService, accountService, purchaseService).run();
    }
}