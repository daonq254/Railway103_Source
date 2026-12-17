package com.vti.frontend;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Demo5_HashMap {
	public static void main(String[] args) {
		System.out.println("Danh sách các bạn học viên lớp R103");

		Map<Integer, String> student_hashMap = new HashMap<Integer, String>();

//		thêm các phần tử
//		student_hashMap.put(1, "Mai Trung Hiếu");
//		student_hashMap.put(2, "Anh Khoa");
//		student_hashMap.put(3, "Nguyễn Thị Ngọc Anh");
//		student_hashMap.put(4, "Lê Minh Nhật");
//		student_hashMap.put(5, "Trần Minh Thắng");
//		student_hashMap.put(6, "Nguyễn Võ Tiến Đạt");
//		student_hashMap.put(7, "Trương Trung Hiếu");
//		student_hashMap.put(8, "Nguyễn Quốc Cường");
//		student_hashMap.put(9, "Lê Thế Hải");
//		student_hashMap.put(10, "Nguyễn Hồng Phú");
//		student_hashMap.put(11, "Trần Hương Thịnh");
//		student_hashMap.put(12, "Nguyễn Văn Thao");
//		student_hashMap.put(13, "Lê Hồng Phước");

		student_hashMap.put(1001, "Mai Trung Hiếu");
		student_hashMap.put(20, "Anh Khoa");
		student_hashMap.put(3002, "Nguyễn Thị Ngọc Anh");
		student_hashMap.put(4, "Lê Minh Nhật");
		student_hashMap.put(5, "Trần Minh Thắng");
		student_hashMap.put(60001, "Nguyễn Võ Tiến Đạt");
		student_hashMap.put(6000, "Trương Trung Hiếu");
		student_hashMap.put(8, "Nguyễn Quốc Cường");
		student_hashMap.put(9, "Lê Thế Hải");
		student_hashMap.put(10000, "Nguyễn Hồng Phú");
		student_hashMap.put(11, "Trần Hương Thịnh");
		student_hashMap.put(12, "Nguyễn Văn Thao");
		student_hashMap.put(13, "Lê Hồng Phước");

//		Hiển thị các phần tử trong Map
//		student_hashMap.entrySet()
		for (Entry<Integer, String> entryStudent : student_hashMap.entrySet()) {
			System.out.println(entryStudent.getKey() + "      " + entryStudent.getValue());
		}

//		
		System.out.println("-------------------");
		System.out.println(student_hashMap.get(60001));
	}
}
