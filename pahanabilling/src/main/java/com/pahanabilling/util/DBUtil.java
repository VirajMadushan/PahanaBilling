package com.pahanabilling.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBUtil {
    private static final String PROPS = "db.properties";
    private static String url;
    private static String user;
    private static String pass;

    static {
        loadProps();
        try { Class.forName("com.mysql.cj.jdbc.Driver"); }
        catch (ClassNotFoundException e) { throw new RuntimeException("MySQL Driver not found", e); }
    }
    private DBUtil() {}

    private static void loadProps() {
        try (InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(PROPS)) {
            Properties p = new Properties();
            if (is != null) {
                p.load(is);
                url  = p.getProperty("db.url");
                user = p.getProperty("db.user");
                pass = p.getProperty("db.pass");
            } else {
                // fallback defaults (edit as needed)
                url  = "jdbc:mysql://localhost:3306/pahana_billing?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
                user = "root";
                pass = "1234";
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}
