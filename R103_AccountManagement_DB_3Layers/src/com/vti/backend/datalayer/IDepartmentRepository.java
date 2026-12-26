package com.vti.backend.datalayer;

import java.sql.SQLException;
import java.util.List;

import com.vti.entity.Department;

public interface IDepartmentRepository {
	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException;

	public Department getDepartmentByID(int idFind) throws ClassNotFoundException, SQLException;

	public Boolean createNewDepartment(String newNameDepartment) throws ClassNotFoundException, SQLException;
}
