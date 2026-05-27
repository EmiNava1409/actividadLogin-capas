package com.loginmvc.persistence;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/login_mvc";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "1234";

    public static Connection conectar() {

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}