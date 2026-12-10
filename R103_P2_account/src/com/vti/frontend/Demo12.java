package com.vti.frontend;

import com.vti.entity.Department;

public class Demo12 {
	public static void main(String[] args) {
		Department department1 = new Department();
		department1.id = 1;
		department1.name = "Dep1";

		Department department2 = new Department();
		department1.id = 2;
		department1.name = "Dep2";

		Department department3 = new Department();
		department1.id = 3;
		department1.name = "Dep3";

		Department[] departments = { department1, department2, department3 };
		try {
			System.out.println(departments[10]);
		} catch (Exception e) {
			System.out.println("Không tồn tại phần tử này");
		}

	}
}
