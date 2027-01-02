package ru.netology.deadline.db;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtilsHelper {
    private static final QueryRunner QUERY_RUNNER = new QueryRunner();

    private static final String DB_URL =
            System.getProperty("db.url", "jdbc:mysql://localhost:3306/app?serverTimezone=UTC");
    private static final String DB_USER =
            System.getProperty("db.user", "app");
    private static final String DB_PASS =
            System.getProperty("db.pass", "app");

    private DbUtilsHelper() {}

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public static void clearCodes() {
        try (Connection conn = getConnection()) {
            QUERY_RUNNER.update(conn, "DELETE FROM auth_codes");
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки auth_codes: " + e.getMessage(), e);
        }
    }

    public static String getLastVerificationCode(String login) {
        String sql = "SELECT code FROM auth_codes " +
                "WHERE user_id = (SELECT id FROM users WHERE login = ?) " +
                "ORDER BY created DESC LIMIT 1";
        try (Connection conn = getConnection()) {
            return QUERY_RUNNER.query(conn, sql, new ScalarHandler<>(), login);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения кода из БД: " + e.getMessage(), e);
        }
    }

    public static void cleanDatabase() {
        try (Connection conn = getConnection()) {
            QUERY_RUNNER.update(conn, "DELETE FROM auth_codes");
            QUERY_RUNNER.update(conn, "DELETE FROM card_transactions");
            QUERY_RUNNER.update(conn, "DELETE FROM cards");
            QUERY_RUNNER.update(conn, "DELETE FROM users"); // users — последней
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки БД: " + e.getMessage(), e);
        }
    }
}
            QUERY_RUNNER.update(conn, "DELETE FROM card_transactions");
            QUERY_RUNNER.update(conn, "DELETE FROM cards");
            QUERY_RUNNER.update(conn, "DELETE FROM users");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
