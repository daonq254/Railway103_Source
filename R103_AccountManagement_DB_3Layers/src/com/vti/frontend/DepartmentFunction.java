package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.vti.backend.presentationlayer.DepartmentController;
import com.vti.entity.Department;
import com.vti.utils.ScannerUtils;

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

// Hàm tìm kiếm phòng ban theo ID
	public void getDepartmentByID() throws ClassNotFoundException, SQLException {
		System.out.println(" Tìm kiếm phòng ban theo ID");
		System.out.println("Bạn hãy nhập vào ID của phòng ban cần tìm kiếm");
		int idFind = ScannerUtils.inputIntPositive();
//		Tìm phòng ban theo ID
		Department department = departmentController.getDepartmentByID(idFind);

//		Hiển thị
		if (department != null) {
			String leftAlignFormat = "| %-6d | %-21s |%n";
			System.out.format("+--------+-----------------------+%n");
			System.out.format("|   ID   | Department Name       |%n");
			System.out.format("+--------+-----------------------+%n");
			System.out.format(leftAlignFormat, department.getId(), department.getName());
			System.out.format("+--------+-----------------------+%n");
		} else {
			System.out.println("Không tồn tại phòng này trên HT");
		}

	}

	public void createNewDepartment() throws ClassNotFoundException, SQLException {
		System.out.println("Tạo phòng ban mới");
		System.out.println("Mời bạn nhập vào tên phòng ban cần tạo");
		String newNameDepartment = ScannerUtils.inputString();

		Boolean result_CreateNewDepartment = departmentController.createNewDepartment(newNameDepartment);

		if (result_CreateNewDepartment) {
			System.out.println("Tạo mới phòng ban thành công");
		} else {
			System.out.println("Tạo mới phòng ban Không thành công");

		}
	}

	public void updateDepartmentName() throws ClassNotFoundException, SQLException {
		System.out.println("Chức năng cập nhật tên phòng ban");
		System.out.println("Mời bạn nhập vào ID của phòng ban");
		int id_Update = ScannerUtils.inputIntPositive();

		System.out.println("Mời bạn nhập vào tên mới của phòng ban");
		String newName = ScannerUtils.inputString();

		Boolean resultUpdate = departmentController.updateDepartmentName(id_Update, newName);
	}

}
