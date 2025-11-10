package com.inventory.dao;

	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.util.Properties;
	import java.io.InputStream;

	public class DBConnection {
	    private static Connection connection;

	    private DBConnection() {}

	    public static synchronized Connection getConnection() throws Exception {
	        if (connection == null || connection.isClosed()) {
	            Properties props = new Properties();
	            InputStream is = DBConnection.class.getClassLoader().getResourceAsStream("db.properties");
	            if (is == null) {
	                throw new Exception("db.properties not found in classpath");
	            }
	            props.load(is);
	            String url = props.getProperty("db.url");
	            String user = props.getProperty("db.username");
	            String pass = props.getProperty("db.password");

	            Class.forName("com.mysql.cj.jdbc.Driver");
	            connection = DriverManager.getConnection(url, user, pass);
	        }
	        return connection;
	    }
	}

