package com.vti.frontend;

import java.util.ArrayList;
import java.util.Iterator;

public class Demo8_ArrayList {
	public static void main(String[] args) {
// Tạo mảng dùng để lưu trữ tên các bạn học viên trong lớp
		ArrayList<String> traineeArrayList = new ArrayList<String>();
		traineeArrayList.add("Ngọc Anh");
		traineeArrayList.add("Hiếu");
		traineeArrayList.add("Khoa");
		traineeArrayList.add("Nam");
		traineeArrayList.add("Trung");

//		
//		
//		
		traineeArrayList.add("Minh Nhật");

		System.out.println(traineeArrayList.get(0));
		System.out.println(traineeArrayList.get(5));
		System.out.println("-------------");
//		ForEach
		for (String name : traineeArrayList) {
			System.out.println(name);
		}
//		for
		System.out.println("---------------");
		for (int i = 0; i <= 5; i++) {
			System.out.println(traineeArrayList.get(i));

		}
//		Sử dụng Iterator
		System.out.println("-------Iterator--------");

		Iterator<String> iterator = traineeArrayList.iterator();
		while (iterator.hasNext()) {
			String name = iterator.next();
			System.out.println(name);
		}
	}
}
