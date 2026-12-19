package com.vti.frontend;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.vti.utils.ScannerUtils;

public class Program2 {
	public static void main(String[] args) {
//		Chức năng 1: Hiển thị danh sách phòng ban
		String url = "jdbc:mysql://localhost:3306/testingsystem?autoReconnect=true&useSSL=false&characterEncoding=latin1";
		String user = "root";
		String password = "root";
		try {
			Connection connection = DriverManager.getConnection(url, user, password);

			System.out.println("Mời bạn nhập thông tin phòng ban cần thêm");
			String departmentName = ScannerUtils.inputString();

			String sql_insertDepartment = "INSERT INTO department(DepartmentName) VALUES (?)";

			PreparedStatement preparedStatement = connection.prepareStatement(sql_insertDepartment);
//			"INSERT INTO department(DepartmentName) VALUES ('departmentName')";
			preparedStatement.setString(1, departmentName);
			int resutl = preparedStatement.executeUpdate();
			if (resutl == 0) {
				System.out.println("Đã có lỗi xảy ra");
			} else {
				System.out.println("Thêm mới thành công");

			}
//			Statement statement = connection.createStatement();
//			String sql_insertDepartment = "INSERT INTO department(DepartmentName) VALUES ('Test_1')";
//
//			int resutlt = statement.executeUpdate(sql_insertDepartment);
//
//			if (resutlt == 0) {
//				System.out.println("Đã có lỗi xảy ra");
//			} else {
//				System.out.println("Thêm mới thành công");
//
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
