package com.example.steammarket;

import com.example.steammarket.controller.AccountServlet;
import com.example.steammarket.controller.OrderServlet;
import com.example.steammarket.controller.TopUpServlet;
import com.example.steammarket.controller.UserServlet;
import com.example.steammarket.repository.JdbcOrderRepository;
import com.example.steammarket.repository.JdbcSteamAccountRepository;
import com.example.steammarket.repository.JdbcUserRepository;
import com.example.steammarket.repository.OrderRepository;
import com.example.steammarket.repository.SteamAccountRepository;
import com.example.steammarket.repository.UserRepository;
import com.example.steammarket.service.PurchaseService;
import com.example.steammarket.service.SteamAccountService;
import com.example.steammarket.service.UserService;
import org.apache.catalina.Context;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class MainServlet {

    private static final int PORT = 8080;

    public static void main(String[] args) throws Exception {
        UserRepository userRepository = new JdbcUserRepository();
        SteamAccountRepository accountRepository = new JdbcSteamAccountRepository();
        OrderRepository orderRepository = new JdbcOrderRepository();

        UserService userService = new UserService(userRepository);
        SteamAccountService accountService = new SteamAccountService(accountRepository, userRepository);
        PurchaseService purchaseService = new PurchaseService(userRepository, accountRepository, orderRepository);

        Tomcat tomcat = new Tomcat();
        tomcat.setPort(PORT);
        tomcat.getConnector();

        Context ctx = tomcat.addContext("", new File(".").getAbsolutePath());

        Tomcat.addServlet(ctx, "UserServlet", new UserServlet(userService));
        ctx.addServletMappingDecoded("/api/users", "UserServlet");

        Tomcat.addServlet(ctx, "TopUpServlet", new TopUpServlet(userService));
        ctx.addServletMappingDecoded("/api/users/topup", "TopUpServlet");

        Tomcat.addServlet(ctx, "AccountServlet", new AccountServlet(accountService));
        ctx.addServletMappingDecoded("/api/accounts", "AccountServlet");

        Tomcat.addServlet(ctx, "OrderServlet", new OrderServlet(purchaseService));
        ctx.addServletMappingDecoded("/api/orders", "OrderServlet");

        System.out.println("🚀 Сервер Tomcat успешно запущен на порту: " + PORT);
        System.out.println("Готов принимать запросы из Postman...");
        tomcat.start();
        tomcat.getServer().await();
    }
}