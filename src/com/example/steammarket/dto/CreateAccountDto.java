package com.example.steammarket.dto;
import java.math.BigDecimal;
public record CreateAccountDto(Long sellerId, String title, String login, String password, BigDecimal price, Integer gamesCount, Boolean hasCs2) {}