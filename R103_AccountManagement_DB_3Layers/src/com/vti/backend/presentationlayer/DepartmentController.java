package com.vti.backend.presentationlayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.businesslayer.DepartmentService;
import com.vti.backend.businesslayer.IDepartmentService;
import com.vti.entity.Department;

public class DepartmentController {
	IDepartmentService departmentService;

	public DepartmentController() throws FileNotFoundException, IOException {
		departmentService = new DepartmentService();
	}

// Lấy danh sách phòng ban
	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException {
//		Kiểm tra dữ liệu
//		Xử lý Exception
		return departmentService.getListDepartment();

	}

//	Tìm phòng ban theo ID
	public Department getDepartmentByID(int idFind) throws ClassNotFoundException, SQLException {
		return departmentService.getDepartmentByID(idFind);
	}

	public Boolean createNewDepartment(String newNameDepartment) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return departmentService.createNewDepartment(newNameDepartment);
	}

	public Boolean updateDepartmentName(int id_Update, String newName) throws ClassNotFoundException, SQLException {
		// TODO Auto-generated method stub
		return departmentService.updateDepartmentName(id_Update, newName);
	}

}
