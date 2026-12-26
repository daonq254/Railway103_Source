package com.vti.frontend;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

import com.vti.utils.ScannerUtils;

public class Program {
	public static void main(String[] args) throws Exception {
		while (true) {
			String leftAlignFormat = "| %-72s |%n";
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format("|                        Choose please                                     |%n");
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Quản lý nhân viên.");
			System.out.format(leftAlignFormat, "2. Quản lý phòng ban.");
			System.out.format(leftAlignFormat, "3. Quản lý vị trí.");
			System.out.format(leftAlignFormat, "4. Thoát chương trình.");
			switch (ScannerUtils.inputIntPositive()) {
			case 1:
				getMenuAccount();
				break;
			case 2:
				getMenuDepartment();
				break;
			case 3:
				getMenuPosition();
				break;
			case 4:
				return;
			default:
				System.out.println("Nhập lại:");
				break;
			}
		}

	}

//	Menu Department
	private static void getMenuDepartment()
			throws ClassNotFoundException, FileNotFoundException, SQLException, IOException {
		DepartmentFunction departmentFunction = new DepartmentFunction();

		while (true) {
			String leftAlignFormat = "| %-72s |%n";
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format("|                        Choose please                                     |%n");
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Get list department");
			System.out.format(leftAlignFormat, "2. Get department by id");
			System.out.format(leftAlignFormat, "3. Check department name exists");
			System.out.format(leftAlignFormat, "4. create new department");
			System.out.format(leftAlignFormat, "5. update department");
			System.out.format(leftAlignFormat, "6. Delete department ID");
			System.out.format(leftAlignFormat, "7. Exit");
			System.out.format("+--------------------------------------------------------------------------+%n");
			switch (ScannerUtils.inputIntPositive()) {
			case 1:
//				Hiển thị danh sách phòng ban
				departmentFunction.getListDepartment();
				break;
			case 2:
				departmentFunction.getDepartmentByID();
				break;
			case 3:
				break;
			case 4:
				departmentFunction.createNewDepartment();
				break;
			case 5:
				departmentFunction.updateDepartmentName();
				break;
			case 6:
				break;
			case 7:
				return;
			default:
				System.out.println("Nhập lại:");
				break;
			}
		}

	}

//	Menu Position
	private static void getMenuPosition()
			throws ClassNotFoundException, FileNotFoundException, SQLException, IOException {
		while (true) {
			String leftAlignFormat = "| %-72s |%n";
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format("|                        Choose please                                     |%n");
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Get list possition");
			System.out.format(leftAlignFormat, "2. Get possition by id");
			System.out.format(leftAlignFormat, "3. Exit");
			System.out.format("+--------------------------------------------------------------------------+%n");
			switch (ScannerUtils.inputIntPositive()) {
			case 1:
				break;
			case 2:
				break;
			case 3:
				return;
			default:
				System.out.println("Nhập lại:");
				break;
			}
		}

	}

//	Menu Account
	private static void getMenuAccount() throws Exception {
		while (true) {
			String leftAlignFormat = "| %-72s |%n";
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format("|                        Choose please                                     |%n");
			System.out.format("+--------------------------------------------------------------------------+%n");
			System.out.format(leftAlignFormat, "1. Read data – get list account");
			System.out.format(leftAlignFormat, "2. Read data – get account by id");
			System.out.format(leftAlignFormat, "3. Check account name exists");
			System.out.format(leftAlignFormat, "4. create account");
			System.out.format(leftAlignFormat, "5. update account");
			System.out.format(leftAlignFormat, "6. Delete by ID");
			System.out.format(leftAlignFormat, "7. Exit");
			System.out.format("+--------------------------------------------------------------------------+%n");
			switch (ScannerUtils.inputIntPositive()) {
			case 1:

				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				break;
			case 6:
				break;
			case 7:
				return;
			default:
				System.out.println("Nhập lại:");
				break;
			}
		}
	}

}
