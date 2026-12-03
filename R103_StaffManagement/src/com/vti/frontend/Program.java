package com.vti.frontend;

import java.util.Scanner;

import com.vti.backend.StaffManagement;

public class Program {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		StaffManagement staffManagement = new StaffManagement();
		while (true) {
			// Hiển thị menu cho người sử dụng
			System.out.println("======================================================================");
			System.out.println("=================Lựa chọn chức năng bạn muốn sử dụng==================");
			System.out.println("===              1. Thêm mới cán bộ.                               ===");
			System.out.println("===              2. Tìm kiếm theo họ tên.                          ===");
			System.out.println("===              3. Hiện thị thông tin về danh sách các cán bộ.    ===");
			System.out.println("===              4. Nhập vào tên của cán bộ và delete cán bộ đó    ===");
			System.out.println("===              5. Thoát khỏi chương trình.                       ===");
			System.out.println("======================================================================");

			int menuChoose = scanner.nextInt();

			switch (menuChoose) {
			case 1:
				System.out.println("Thêm mới cán bộ");
				staffManagement.addNewStaff();
				break;
			case 2:
				System.out.println("Tìm kiếm theo họ tên. ");
				staffManagement.findByName();
				break;

			case 3:
				System.out.println("Hiện thị thông tin về danh sách các cán bộ");
				staffManagement.showListStaff();
				break;
			default:
				break;
			}
		}

	}
}
