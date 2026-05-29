package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            return DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:orclp",
                    "system",
                    "Vulanchi1210"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}