package com.example.steammarket.dto;
import java.math.BigDecimal;
public record CreateUserDto(String username, String email, BigDecimal balance) {}