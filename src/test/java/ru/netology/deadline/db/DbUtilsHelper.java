package ru.netology.deadline.db;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtilsHelper {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/app";
    private static final String DB_USER = "app";
    private static final String DB_PASS = "app";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public static String getLastVerificationCode(String login) {
        String sql = "SELECT code FROM auth_codes WHERE user_id = (SELECT id FROM users WHERE login = ?) ORDER BY id DESC LIMIT 1";
        try (Connection conn = getConnection()) {
            QueryRunner runner = new QueryRunner();
            return runner.query(conn, sql, new ScalarHandler<>(), login);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении кода из БД: " + e.getMessage(), e);
        }
    }

    public static void clearCodes() {
        String sql = "DELETE FROM auth_codes";
        try (Connection conn = getConnection()) {
            new QueryRunner().update(conn, sql);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при очистке БД: " + e.getMessage(), e);
        }
    }

    public static void cleanDatabase() {
        try (Connection conn = getConnection()) {
            QueryRunner runner = new QueryRunner();
            // Порядок важен: сначала зависимые таблицы, users — последней
            runner.update(conn, "DELETE FROM auth_codes");
            runner.update(conn, "DELETE FROM card_transactions");
            runner.update(conn, "DELETE FROM cards");
            runner.update(conn, "DELETE FROM users");
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при очистке БД: " + e.getMessage(), e);
        }
    }
}
