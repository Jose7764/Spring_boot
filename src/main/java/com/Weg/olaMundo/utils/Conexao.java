package com.Weg.olaMundo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String url = "jdbc:mysql://localhost:3306/api_teste";
    private static final String user = "root";
    private static final String pass = "mysqlPW";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(url,user,pass);
    }
}