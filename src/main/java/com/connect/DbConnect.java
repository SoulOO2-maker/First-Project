package com.connect;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnect {
	
	public static Connection getConnection() throws Exception {
		
		Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection("jdbc:postgresql://localhost:5432/First","postgres","kmdsainju");
	
	}
	
	
}
