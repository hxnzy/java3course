package com.example.steammarket.controller;

import com.example.steammarket.dto.PurchaseDto;
import com.example.steammarket.model.Order;
import com.example.steammarket.service.PurchaseService;
import com.example.steammarket.util.JsonUtil;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public class OrderServlet extends HttpServlet {

    private final PurchaseService purchaseService;

    public OrderServlet(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String buyerIdParam = req.getParameter("buyerId");
        if (buyerIdParam == null || buyerIdParam.isBlank()) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, "Параметр 'buyerId' обязателен");
            return;
        }
        try {
            Long buyerId = Long.parseLong(buyerIdParam);
            JsonUtil.sendJson(resp, HttpServletResponse.SC_OK, purchaseService.getUserOrders(buyerId));
        } catch (Exception e) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        try {
            PurchaseDto dto = JsonUtil.getMapper().readValue(req.getInputStream(), PurchaseDto.class);
            Order order = purchaseService.purchase(dto.buyerId(), dto.accountId());
            JsonUtil.sendJson(resp, HttpServletResponse.SC_CREATED, order);
        } catch (Exception e) {
            JsonUtil.sendError(resp, HttpServletResponse.SC_BAD_REQUEST, e.getMessage());
        }
    }
}