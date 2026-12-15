package com.vti.frontend;

import java.util.Set;
import java.util.TreeSet;

public class Demo4_HashSet {
	public static void main(String[] args) {
//		Set<String> students_HashSet = new HashSet<String>();
//
//		students_HashSet.add("Hiếu");
//		students_HashSet.add("Bảy");
//		students_HashSet.add("Nam");
//		students_HashSet.add("Hiếu");
//		students_HashSet.add("Nhật");
//
//		System.out.println("DS các bạn học viên");
//		for (String student : students_HashSet) {
//			System.out.println(student);
//		}

		Set<String> students_Treeset = new TreeSet<String>();

		students_Treeset.add("Hiếu");
		students_Treeset.add("Aảy");
		students_Treeset.add("Dam");
		students_Treeset.add("Biếu");
		students_Treeset.add("Chật");

		System.out.println("DS các bạn học viên");
		for (String student : students_Treeset) {
			System.out.println(student);
		}

	}
}
