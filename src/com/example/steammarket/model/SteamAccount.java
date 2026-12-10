package com.example.steammarket.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SteamAccount {
    private Long id;
    private String title;
    private String login;
    private String password;
    private BigDecimal price;
    private Integer gamesCount;
    private Boolean hasCs2;
    private AccountStatus status;
    private Long sellerId;
    private LocalDateTime createdAt;

    public SteamAccount() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public Integer getGamesCount() { return gamesCount; }
    public void setGamesCount(Integer gamesCount) { this.gamesCount = gamesCount; }

    public Boolean getHasCs2() { return hasCs2; }
    public void setHasCs2(Boolean hasCs2) { this.hasCs2 = hasCs2; }

    public AccountStatus getStatus() { return status; }
    public void setStatus(AccountStatus status) { this.status = status; }

    public Long getSellerId() { return sellerId; }
    public void setSellerId(Long sellerId) { this.sellerId = sellerId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "SteamAccount{id=%d, title='%s', price=%s, games=%d, cs2=%s, status=%s, sellerId=%d}"
                .formatted(id, title, price, gamesCount, hasCs2, status, sellerId);
    }
}