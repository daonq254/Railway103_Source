package com.vti.frontend;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo1_Arraylist {
	public static void main(String[] args) {
		System.out.println("_Arraylist__");

		ArrayList<String> students = new ArrayList<String>();
		students.add("Trung Hiếu");
		students.add("Nguyễn An");
		students.add("Trần Bình");
		students.add("Lê Chi");
		students.add("Phạm Dũng");

//		for (String student : students) {
//			System.out.println(student);
//		}
//		System.out.println(students.get(1));
//		System.out.println(students.get(2));

		Iterator<String> iterator = students.iterator();
//		Xóa bạn Trần Bình
		while (iterator.hasNext()) {
			String student = iterator.next();
			if (student.equals("Trần Bình")) {
				iterator.remove();
			}
		}

//		Hiển thị
		iterator = students.iterator();
		while (iterator.hasNext()) {
			String student = iterator.next();

			System.out.println(student);
		}

	}
}
