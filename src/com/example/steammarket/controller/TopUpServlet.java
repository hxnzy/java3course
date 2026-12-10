package com.example.steammarket.controller;

import com.example.steammarket.dto.TopUpDto;
import com.example.steammarket.service.UserService;
import com.example.steammarket.util.JsonUtil;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class TopUpServlet extends HttpServlet {

    private final UserService userService;

    public TopUpServlet(UserService userService) {
        this.userService = userService;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            TopUpDto dto = JsonUtil.getMapper().readValue(req.getInputStream(), TopUpDto.class);
            userService.topUp(dto.userId(), dto.amount());
            JsonUtil.sendJson(resp, HttpServletResponse.SC_OK, userService.getById(dto.userId()));
        } catch (Exception e) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}