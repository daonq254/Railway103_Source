package com.vti.backend.businesslayer;

import java.sql.SQLException;
import java.util.List;

import com.vti.entity.Department;

public interface IDepartmentService {
	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException;

	public Department getDepartmentByID(int idFind) throws ClassNotFoundException, SQLException;

	public Boolean createNewDepartment(String newNameDepartment) throws ClassNotFoundException, SQLException;

	public Boolean updateDepartmentName(int id_Update, String newName) throws ClassNotFoundException, SQLException;
}
