package com.vti.frontend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Program {
	public static void main(String[] args) {
//	Chức năng 1: Hiển thị danh sách phòng ban
		String url = "jdbc:mysql://localhost:3306/testingsystem?autoReconnect=true&useSSL=false&characterEncoding=latin1";
		String user = "root";
		String password = "root";
		try {
			Connection connection = DriverManager.getConnection(url, user, password);
			Statement statement = connection.createStatement();
// SQL
			String sql_getListDepartment = "SELECT * FROM department";
			ResultSet resultSet = statement.executeQuery(sql_getListDepartment);

//			
			while (resultSet.next()) {
				System.out.println(
//						resultSet.getInt("DepartmentID") + "          " + resultSet.getString("DepartmentName"));
						resultSet.getInt(1) + "          " + resultSet.getString(2));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
