package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

import com.vti.backend.DepartmentBackend;
import com.vti.utils.ScannerUtils;

public class Program5 {
	public static void main(String[] args)
			throws FileNotFoundException, IOException, ClassNotFoundException, SQLException {
		System.out.println("Chương trình quản lý phòng ban");
		DepartmentBackend departmentBackend = new DepartmentBackend();

		while (true) {
			// Hiển thị menu cho người sử dụng
			System.out.println("======================================================================");
			System.out.println("=================Lựa chọn chức năng bạn muốn sử dụng==================");
			System.out.println("===              1. Hiển thị danh sách phòng ban.                  ===");
			System.out.println("===              2. Thêm mới phòng ban.                            ===");
			System.out.println("===              3. Xóa phòng ban                                  ===");
			System.out.println("===              4. Cập nhật phòng ban    ===");
			System.out.println("===              5. Thoát khỏi chương trình.                       ===");
			System.out.println("======================================================================");

			int menuChoose = ScannerUtils.inputInt();

			switch (menuChoose) {
			case 1:
				System.out.println("Hiển thị danh sách phòng ban.");
				departmentBackend.showListDepartment();
				break;
			case 2:
				System.out.println("Thêm mới phòng ban. ");
				departmentBackend.addNewDepartment();
				break;

			case 3:
				System.out.println("Xóa phòng ban ");
				break;

			case 4:
				System.out.println("Cập nhật phòng ban");
				break;

			case 5:
				return;
			default:
				break;
			}
		}
	}
}
