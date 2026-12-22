package com.vti.backend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.dao.DepartmentDAO;
import com.vti.entity.Department;

public class DepartmentBackend {
	private DepartmentDAO departmentDAO;

	public DepartmentBackend() throws FileNotFoundException, IOException {
		departmentDAO = new DepartmentDAO();
	}

	// Hiển thị danh sách phòng ban.
	public void showListDepartment() throws ClassNotFoundException, SQLException {
// Có danh sách phòng ban ở DB
		List<Department> listDepartments = departmentDAO.getListDepartmentDAO();

//		
//		In thông tin phòng ban
		for (Department department : listDepartments) {
			System.out.println(department.toString());
		}

	}

//	Thêm mới phòng ban.
	public void addNewDepartment() {

	}
}
