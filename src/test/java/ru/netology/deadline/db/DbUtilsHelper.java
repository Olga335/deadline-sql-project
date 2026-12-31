package ru.netology.deadline.data;

import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtilsHelper {

    private static final QueryRunner QUERY_RUNNER = new QueryRunner();

    private DbUtilsHelper() {
    }

    private static Connection getConn() throws SQLException {
        return DriverManager.getConnection(
                System.getProperty("db.url", "jdbc:mysql://localhost:3306/deadline"),
                System.getProperty("db.user", "app"),
                System.getProperty("db.pass", "pass")
        );
    }

    public static String getLastAuthCode() {
        var sql = "SELECT code FROM auth_codes ORDER BY created DESC LIMIT 1";
        try (var conn = getConn()) {
            return QUERY_RUNNER.query(conn, sql, new ScalarHandler<>());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void clearDatabase() {
        try (var conn = getConn()) {
            QUERY_RUNNER.update(conn, "DELETE FROM auth_codes");
            QUERY_RUNNER.update(conn, "DELETE FROM card_transactions");
            QUERY_RUNNER.update(conn, "DELETE FROM cards");
            QUERY_RUNNER.update(conn, "DELETE FROM users");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
