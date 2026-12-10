package com.example.steammarket.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DbConnection {
    //создастся папка data в корне проекта
    private static final String URL = "jdbc:h2:./data/steamdb;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    static {
        try {
            // Загружаем драйвер H2
            Class.forName("org.h2.Driver");

            // Автоматически читаем schema.sql и создаем таблицы
            try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
                var is = DbConnection.class.getClassLoader().getResourceAsStream("schema.sql");
                if (is != null) {
                    String sql = new String(is.readAllBytes());
                    for (String statement : sql.split(";")) {
                        if (!statement.isBlank()) {
                            stmt.execute(statement);
                        }
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка инициализации БД", e);
        }
    }

    // Метод, который будет вызываться из репозиториев
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}