package com.vti.frontend;

import com.vti.entity.Student;

public class Demo8_Generic {
	public static void main(String[] args) {
//		Student student1 = new Student(1, "Student1");
//		Student student2 = new Student(1, "Student2");
//
//		System.out.println(student1.toString());
//		System.out.println(student2.toString());

		Student<Integer> student1 = new Student<Integer>(1, "Daonq1");
		Student<Integer> student2 = new Student<Integer>(2, "Daonq2");

		Student<String> student3 = new Student<String>("VTI003", "Ngọc Anh");

		Student<Double> student4 = new Student<Double>(0.004, "Anh Khoa");

		System.out.println(student1.toString());
		System.out.println(student2.toString());
		System.out.println(student3.toString());
		System.out.println(student4.toString());
	}
}
