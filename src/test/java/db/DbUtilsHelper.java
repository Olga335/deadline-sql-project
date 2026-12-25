package db;

import org.apache.commons.dbutils.QueryRunner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtilsHelper {
    private static final String URL = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://localhost:3306/app?serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "app");
    private static final String PASS = System.getenv().getOrDefault("DB_PASS", "pass");

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public void cleanDatabase() {
        try (Connection conn = getConnection()) {
            QueryRunner runner = new QueryRunner();
            runner.update(conn, "DELETE FROM auth_codes");
            runner.update(conn, "DELETE FROM card_transactions");
            runner.update(conn, "DELETE FROM cards");
            runner.update(conn, "DELETE FROM users"); // users — последней
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка очистки БД", e);
        }
    }

    public String getLatestAuthCode(String login) {
        try (Connection conn = getConnection()) {
            QueryRunner runner = new QueryRunner();
            return runner.query(conn,
                    "SELECT code FROM auth_codes WHERE user_id = (SELECT id FROM users WHERE login = ?) ORDER BY created DESC LIMIT 1",
                    rs -> { rs.next(); return rs.getString(1); },
                    login);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка получения кода", e);
        }
    }
}
