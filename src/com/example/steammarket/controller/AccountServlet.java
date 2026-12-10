package com.example.steammarket.controller;

import com.example.steammarket.dto.CreateAccountDto;
import com.example.steammarket.model.SteamAccount;
import com.example.steammarket.service.SteamAccountService;
import com.example.steammarket.util.JsonUtil;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class AccountServlet extends HttpServlet {

    private final SteamAccountService accountService;

    public AccountServlet(SteamAccountService accountService) {
        this.accountService = accountService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        JsonUtil.sendJson(resp, HttpServletResponse.SC_OK, accountService.getAvailable());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            CreateAccountDto dto = JsonUtil.getMapper().readValue(req.getInputStream(), CreateAccountDto.class);
            SteamAccount created = accountService.create(
                    dto.sellerId(), dto.title(), dto.login(), dto.password(),
                    dto.price(), dto.gamesCount(), dto.hasCs2()
            );
            JsonUtil.sendJson(resp, HttpServletResponse.SC_CREATED, created);
        } catch (Exception e) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}