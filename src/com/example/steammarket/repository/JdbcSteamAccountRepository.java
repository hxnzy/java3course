package com.example.steammarket.repository;

import com.example.steammarket.db.DbConnection;
import com.example.steammarket.model.AccountStatus;
import com.example.steammarket.model.SteamAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcSteamAccountRepository implements SteamAccountRepository {

    @Override
    public SteamAccount save(SteamAccount acc) {
        String sql = "INSERT INTO steam_accounts (title, login, password, price, games_count, has_cs2, status, seller_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, acc.getTitle());
            ps.setString(2, acc.getLogin());
            ps.setString(3, acc.getPassword());
            ps.setBigDecimal(4, acc.getPrice());
            ps.setInt(5, acc.getGamesCount());
            ps.setBoolean(6, acc.getHasCs2());
            ps.setString(7, acc.getStatus().name());
            ps.setLong(8, acc.getSellerId());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) acc.setId(keys.getLong(1));
            }
            return acc;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<SteamAccount> findById(Long id) {
        String sql = "SELECT * FROM steam_accounts WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(map(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<SteamAccount> findAll() {
        List<SteamAccount> list = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM steam_accounts ORDER BY id")) {
            while (rs.next()) list.add(map(rs));
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<SteamAccount> findByStatus(AccountStatus status) {
        List<SteamAccount> list = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM steam_accounts WHERE status = ?")) {
            ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<SteamAccount> findBySellerId(Long sellerId) {
        List<SteamAccount> list = new ArrayList<>();
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM steam_accounts WHERE seller_id = ?")) {
            ps.setLong(1, sellerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(SteamAccount acc) {
        String sql = "UPDATE steam_accounts SET title=?, login=?, password=?, price=?, games_count=?, has_cs2=?, status=?, seller_id=? WHERE id=?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, acc.getTitle());
            ps.setString(2, acc.getLogin());
            ps.setString(3, acc.getPassword());
            ps.setBigDecimal(4, acc.getPrice());
            ps.setInt(5, acc.getGamesCount());
            ps.setBoolean(6, acc.getHasCs2());
            ps.setString(7, acc.getStatus().name());
            ps.setLong(8, acc.getSellerId());
            ps.setLong(9, acc.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteById(Long id) {
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM steam_accounts WHERE id=?")) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private SteamAccount map(ResultSet rs) throws SQLException {
        SteamAccount a = new SteamAccount();
        a.setId(rs.getLong("id"));
        a.setTitle(rs.getString("title"));
        a.setLogin(rs.getString("login"));
        a.setPassword(rs.getString("password"));
        a.setPrice(rs.getBigDecimal("price"));
        a.setGamesCount(rs.getInt("games_count"));
        a.setHasCs2(rs.getBoolean("has_cs2"));
        a.setStatus(AccountStatus.valueOf(rs.getString("status")));
        a.setSellerId(rs.getLong("seller_id"));
        a.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return a;
    }
}