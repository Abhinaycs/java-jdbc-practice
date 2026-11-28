package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Opens a JDBC connection using environment variables, so no credentials live in the code.
 *   DB_URL      e.g. jdbc:mysql://localhost:3306/jdbc_practice   or   jdbc:oracle:thin:@localhost:1521:xe
 *   DB_USER
 *   DB_PASSWORD
 */
public final class Db {
    private Db() {}

    public static Connection connect() throws SQLException {
        String url = require("DB_URL");
        return DriverManager.getConnection(url, require("DB_USER"), System.getenv().getOrDefault("DB_PASSWORD", ""));
    }

    private static String require(String name) {
        String v = System.getenv(name);
        if (v == null || v.isBlank()) {
            throw new IllegalStateException("Set the " + name + " environment variable (see README)");
        }
        return v;
    }
}
