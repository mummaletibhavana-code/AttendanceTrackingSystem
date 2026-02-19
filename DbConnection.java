package com.codegnan.web.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	
 private static final String url="jdbc:mysql://localhost:3306/schoolies";
 private static final String username="root";
 private static final String password="123";
 
 public static Connection getConnection()throws SQLException {
	 return DriverManager.getConnection(url,username,password);
	 
 }
 
}
