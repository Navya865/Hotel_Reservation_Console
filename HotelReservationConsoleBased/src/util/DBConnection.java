package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static String  url = "jdbc:mysql://localhost:3306/hotel_reservation_db";
	private static String user = "root";
	private static String pass = "root";
	private static Connection con = null;
	public static Connection getConnection() {
		 
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url,user,pass);
		} catch (ClassNotFoundException e) {
			System.err.println("Driver Not Found!!");
			e.printStackTrace();
		} catch (SQLException e) {
			System.err.println("Connection Failed !!");
			e.printStackTrace();
		}
		return con;
	}
	

}
