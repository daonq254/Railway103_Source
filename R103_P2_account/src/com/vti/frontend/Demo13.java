package com.vti.frontend;

import com.vti.entity.Student;

public class Demo13 {
	public static void main(String[] args) {
		Student.className = "Railway103";

		Student student1 = new Student();
		student1.setId(1);
		student1.setName("Student1");
//		student1.setClassName("Railway103");

		Student student2 = new Student();
		student2.setId(2);
		student2.setName("Student2");
//		student2.setClassName("Railway103");

		Student student3 = new Student();
		student3.setId(23);
		student3.setName("Student3");
//		student3.setClassName("Railway103");

		System.out.println("student1: " + student1.getId() + " " + student1.getName() + " " + student1.getClassName());
		System.out.println("student2: " + student2.getId() + " " + student2.getName() + " " + student2.getClassName());
		System.out.println("-----------------");

		student1.setClassName("Railway103_Update");

		System.out.println("student1: " + student1.getId() + " " + student1.getName() + " " + student1.getClassName());
		System.out.println("student2: " + student2.getId() + " " + student2.getName() + " " + student2.getClassName());
//		...

//		System.out.println(student1.toString());
//		System.out.println(student2.toString());
//		System.out.println(student3.toString());

//		VTI chuyển sang lớp MockProject2701

//		student1.setClassName("MockProject2701");
//		student2.setClassName("MockProject2701");
//		student3.setClassName("MockProject2701");

//		Student.className = "MockProject2701";
//		System.out.println("--Sau khi chuyển lớp-");
//		System.out.println(student1.toString());
//		System.out.println(student2.toString());
//		System.out.println(student3.toString());

	}
}
