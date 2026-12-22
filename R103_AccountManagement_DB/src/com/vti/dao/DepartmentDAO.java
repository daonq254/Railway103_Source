package com.vti.dao;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Department;
import com.vti.utils.jdbcUltis;

public class DepartmentDAO {
	private jdbcUltis jdbc;

	public DepartmentDAO() throws FileNotFoundException, IOException {
		jdbc = new jdbcUltis();
	}

	// Xây dựng hàm lấy danh sách phòng ban từ DB
	public List<Department> getListDepartmentDAO() throws ClassNotFoundException, SQLException {
//		Kết nối và thao tác với CSDL để lấy danh sách phòng ban???
		String sql = "SELECT * FROM Department ORDER BY DepartmentID";
		ResultSet resultSet = jdbc.executeQuery(sql);

		List<Department> listDepartments = new ArrayList<Department>();

		while (resultSet.next()) {
//			System.out.println(resultSet.getInt(1) + "          " + resultSet.getString(2));
			Department department = new Department();
			department.setId(resultSet.getInt(1));
			department.setName(resultSet.getString(2));
			listDepartments.add(department);
		}

		jdbc.disConnection();
		return listDepartments;

	}

//	
	public void addNewDepartment() {

	}
}
