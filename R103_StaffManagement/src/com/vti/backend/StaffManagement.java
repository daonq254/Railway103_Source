package com.vti.backend;

import java.util.ArrayList;
import java.util.Scanner;

import com.vti.entity.Engineer;
import com.vti.entity.Staff;
import com.vti.entity.Staff.Gender;

public class StaffManagement {
	private Scanner scanner;
	private ArrayList<Staff> staffList;

	public StaffManagement() {
		super();
		scanner = new Scanner(System.in);
		staffList = new ArrayList<Staff>();
	}

	// thêm mới cán bộ
	public void addNewStaff() {
		System.out.println("Lựa chọn đối tượng cần thêm:");
		System.out.println("1. Thêm Engineer");
		System.out.println("2. Thêm Worker");
		System.out.println("3. Thêm Employee");

//		Scanner scanner = new Scanner(System.in);

		int choose = scanner.nextInt();
		switch (choose) {
		case 1:
			System.out.println("Thêm Engineer");
			System.out.println("Nhập vào tên:");
			String nameEngineer = scanner.next();

			System.out.println("Nhập vào tuổi Engineer: ");
			int ageEngineer = scanner.nextInt();

			System.out.println("Lựa chọn giới tính: 1.MALE, 2.FEMALE, 3.UNKNOWN");
			int genderChoose = scanner.nextInt();
			Gender gender = null;
			switch (genderChoose) {
			case 1:
				gender = Gender.MALE;
				break;
			case 2:
				gender = Gender.FEMALE;
				break;
			case 3:
				gender = Gender.UNKNOWN;
				break;
			default:
				break;
			}
			System.out.println("Nhập vào địa chỉ Engineer: ");
			String addressEngineer = scanner.next();

			System.out.println("Nhập vào chuyên ngành Engineer: ");
			String specializedEngineer = scanner.next();

//			Tạo đối tượng Engineer
			Engineer engineer = new Engineer(nameEngineer, ageEngineer, gender, addressEngineer, specializedEngineer);
			staffList.add(engineer);
			break;
//			Thêm Worker
		case 2:
			System.out.println("Thêm Worker");

			break;
//			Thêm Employee
		case 3:
			System.out.println("Thêm Employee");

			break;
		default:
			break;
		}
	}

//	Hiển thị danh sách cán bộ
	public void showListStaff() {
//		Scanner scanner = new Scanner(System.in);

	}
}
