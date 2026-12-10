package com.example.steammarket.controller;

import com.example.steammarket.model.Order;
import com.example.steammarket.model.SteamAccount;
import com.example.steammarket.model.User;
import com.example.steammarket.service.PurchaseService;
import com.example.steammarket.service.SteamAccountService;
import com.example.steammarket.service.UserService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ConsoleController {

    private final Scanner scanner = new Scanner(System.in);
    private final UserService userService;
    private final SteamAccountService accountService;
    private final PurchaseService purchaseService;

    public ConsoleController(UserService userService,
                             SteamAccountService accountService,
                             PurchaseService purchaseService) {
        this.userService = userService;
        this.accountService = accountService;
        this.purchaseService = purchaseService;
    }

    public void run() {
        while (true) {
            printMainMenu();
            String cmd = scanner.nextLine().trim();
            try {
                switch (cmd) {
                    case "1" -> listUsers();
                    case "2" -> createUser();
                    case "3" -> topUp();
                    case "4" -> listAccounts();
                    case "5" -> createAccount();
                    case "6" -> buyAccount();
                    case "7" -> listOrders();
                    case "0" -> { System.out.println("Выход..."); return; }
                    default -> System.out.println("Неизвестная команда");
                }
            } catch (RuntimeException e) {
                System.out.println("❌ " + e.getMessage());
            } catch (Exception e) {
                System.out.println("⚠️ Ошибка: " + e.getMessage());
            }
        }
    }

    private void printMainMenu() {
        System.out.println("""

                ==== STEAM MARKET CONSOLE ====
                1. Все пользователи
                2. Зарегистрировать пользователя
                3. Пополнить баланс
                4. Доступные аккаунты
                5. Выставить аккаунт на продажу
                6. Купить аккаунт
                7. Заказы пользователя
                0. Выход
                """);
        System.out.print("> ");
    }

    private void listUsers() {
        List<User> users = userService.getAll();
        if (users.isEmpty()) { System.out.println("Список пуст"); return; }
        users.forEach(System.out::println);
    }

    private void createUser() {
        System.out.print("username: ");
        String username = scanner.nextLine().trim();
        System.out.print("email: ");
        String email = scanner.nextLine().trim();
        System.out.print("initial balance (0): ");
        String balStr = scanner.nextLine().trim();
        BigDecimal balance = balStr.isEmpty() ? BigDecimal.ZERO : new BigDecimal(balStr);

        User created = userService.register(username, email, balance);
        System.out.println("✅ Создан: " + created);
    }

    private void topUp() {
        System.out.print("userId: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        System.out.print("amount: ");
        BigDecimal amount = new BigDecimal(scanner.nextLine().trim());
        userService.topUp(id, amount);
        System.out.println("✅ Баланс пополнен. Текущий: " + userService.getById(id).getBalance());
    }

    private void listAccounts() {
        List<SteamAccount> accounts = accountService.getAvailable();
        if (accounts.isEmpty()) { System.out.println("Нет доступных аккаунтов"); return; }
        accounts.forEach(System.out::println);
    }

    private void createAccount() {
        System.out.print("sellerId: ");
        Long sellerId = Long.parseLong(scanner.nextLine().trim());
        System.out.print("title: ");
        String title = scanner.nextLine().trim();
        System.out.print("login: ");
        String login = scanner.nextLine().trim();
        System.out.print("password: ");
        String password = scanner.nextLine().trim();
        System.out.print("price: ");
        BigDecimal price = new BigDecimal(scanner.nextLine().trim());
        System.out.print("gamesCount: ");
        int games = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("hasCs2 (y/n): ");
        boolean cs2 = scanner.nextLine().trim().equalsIgnoreCase("y");

        SteamAccount created = accountService.create(sellerId, title, login, password, price, games, cs2);
        System.out.println("✅ Выставлен: " + created);
    }

    private void buyAccount() {
        System.out.print("buyerId: ");
        Long buyerId = Long.parseLong(scanner.nextLine().trim());
        System.out.print("accountId: ");
        Long accountId = Long.parseLong(scanner.nextLine().trim());

        Order order = purchaseService.purchase(buyerId, accountId);
        System.out.println("✅ Покупка совершена: " + order);
    }

    private void listOrders() {
        System.out.print("buyerId: ");
        Long buyerId = Long.parseLong(scanner.nextLine().trim());
        List<Order> orders = purchaseService.getUserOrders(buyerId);
        if (orders.isEmpty()) { System.out.println("Заказов нет"); return; }
        orders.forEach(System.out::println);
    }
}