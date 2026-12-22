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
//		In theo dạng bảng biểu
		System.out.println("+------------------------+--------------------------+");
		System.out.println("|              ID        |          NAME            |");
		System.out.println("+------------------------+--------------------------+");
//		In thông tin phòng ban
		for (Department department : listDepartments) {
//			System.out.println("|              " + department.getId() + "        |          " + department.getName()
//					+ "            |");

			System.out.format("| %-22d | %-24s |%n", department.getId(), department.getName());
			System.out.println("+---------------------------------------------------+");
		}

	}

//	Thêm mới phòng ban.
	public void addNewDepartment() {

	}
}
