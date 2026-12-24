package com.vti.backend.businesslayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.datalayer.DepartmentRepository;
import com.vti.entity.Department;

public class DepartmentService implements IDepartmentService {
	DepartmentRepository departmentRepository;

	public DepartmentService() throws FileNotFoundException, IOException {
		departmentRepository = new DepartmentRepository();
	}

	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException {
		return departmentRepository.getListDepartment();

	}
}
