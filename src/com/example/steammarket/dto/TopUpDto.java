package com.example.steammarket.dto;
import java.math.BigDecimal;
public record TopUpDto(Long userId, BigDecimal amount) {}