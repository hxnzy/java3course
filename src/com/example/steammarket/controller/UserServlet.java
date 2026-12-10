package com.example.steammarket.controller;

import com.example.steammarket.dto.CreateUserDto;
import com.example.steammarket.model.User;
import com.example.steammarket.service.UserService;
import com.example.steammarket.util.JsonUtil;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class UserServlet extends HttpServlet {

    private final UserService userService;

    public UserServlet(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        JsonUtil.sendJson(resp, HttpServletResponse.SC_OK, userService.getAll());
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            CreateUserDto dto = JsonUtil.getMapper().readValue(req.getInputStream(), CreateUserDto.class);
            User created = userService.register(dto.username(), dto.email(), dto.balance());
            JsonUtil.sendJson(resp, HttpServletResponse.SC_CREATED, created);
        } catch (Exception e) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}