package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.presentationlayer.DepartmentController;
import com.vti.entity.Department;

public class DepartmentFunction {

	DepartmentController departmentController;

	public DepartmentFunction() throws FileNotFoundException, IOException {
		departmentController = new DepartmentController();
	}

	// Hiển thị danh sách phòng ban
	public void getListDepartment() throws ClassNotFoundException, SQLException {
// Lây được danh sách phòng ban DB
		List<Department> listDepartments = departmentController.getListDepartment();

		String leftAlignFormat = "| %-6d | %-21s |%n";
		System.out.format("+--------+-----------------------+%n");
		System.out.format("|   ID   | Department Name       |%n");
		System.out.format("+--------+-----------------------+%n");

		for (Department department : listDepartments) {
			System.out.format(leftAlignFormat, department.getId(), department.getName());
		}
		System.out.format("+--------+-----------------------+%n");

	}
}
