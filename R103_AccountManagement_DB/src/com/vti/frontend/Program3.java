package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Department;
import com.vti.utils.jdbcUltis;

public class Program3 {
	public static void main(String[] args)
			throws FileNotFoundException, IOException, ClassNotFoundException, SQLException {
		jdbcUltis jdbcUltis = new jdbcUltis();

//		Kiểm tra kết nối tới DB
		jdbcUltis.connnectionTestting();
//		Lấy danh sách phòng ban
		String sql_getListDepartment = "SELECT * FROM department";

		ResultSet resultSet = jdbcUltis.executeQuery(sql_getListDepartment);

// Chuyển về các đối tượng để xử lý
		List<Department> listDepartments = new ArrayList<Department>();
		while (resultSet.next()) {
//			System.out.println(resultSet.getInt(1) + "          " + resultSet.getString(2));
			Department department = new Department();
			department.setId(resultSet.getInt(1));
			department.setName(resultSet.getString(2));
			listDepartments.add(department);
		}

//		In thông tin phòng ban
		for (Department department : listDepartments) {
			System.out.println(department.toString());
		}

	}
}
