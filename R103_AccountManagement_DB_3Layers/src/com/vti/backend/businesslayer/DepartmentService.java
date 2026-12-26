package com.vti.backend.businesslayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.datalayer.DepartmentRepository;
import com.vti.backend.datalayer.IDepartmentRepository;
import com.vti.entity.Department;

public class DepartmentService implements IDepartmentService {
	IDepartmentRepository departmentRepository;

	public DepartmentService() throws FileNotFoundException, IOException {
		departmentRepository = new DepartmentRepository();
	}

	@Override
	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException {
//		Logic
//		Logic
		return departmentRepository.getListDepartment();

	}

	@Override
	public Department getDepartmentByID(int idFind) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return departmentRepository.getDepartmentByID(idFind);
	}

	@Override
	public Boolean createNewDepartment(String newNameDepartment) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return departmentRepository.createNewDepartment(newNameDepartment);
	}

	@Override
	public Boolean updateDepartmentName(int id_Update, String newName) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return departmentRepository.updateDepartmentName(id_Update, newName);
	}
}
