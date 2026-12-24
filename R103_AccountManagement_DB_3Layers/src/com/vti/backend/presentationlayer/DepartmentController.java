package com.vti.backend.presentationlayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.businesslayer.DepartmentService;
import com.vti.entity.Department;

public class DepartmentController {
	DepartmentService departmentService;

	public DepartmentController() throws FileNotFoundException, IOException {
		departmentService = new DepartmentService();
	}

	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException {
		return departmentService.getListDepartment();

	}
}
