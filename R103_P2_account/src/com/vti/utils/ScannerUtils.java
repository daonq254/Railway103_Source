package com.vti.utils;

import java.util.Scanner;

public class ScannerUtils {
	private static Scanner scanner = new Scanner(System.in);

// Hàm nhập số nguyên dương
	public static int inputInt() {
//		while (true) {
//			String s = scanner.next();// chuỗi: 10, muoi, abc, 10.7
//			try {
//				Integer resutl = Integer.parseInt(s);
//				return resutl;
//			} catch (Exception e) {
//				System.out.println("Nhập lại");
//			}
//
		while (true)

		{

			try {
				return Integer.parseInt(scanner.next());
			} catch (Exception e) {
				System.err.println("Nhập lại");
			}
		}
	}
}
