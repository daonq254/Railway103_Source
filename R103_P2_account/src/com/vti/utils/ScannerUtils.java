package com.vti.utils;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Scanner;

public class ScannerUtils {
	private static Scanner scanner = new Scanner(System.in);

// Hàm nhập số nguyên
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

	// Hàm nhập số nguyên dương

	public static int inputIntPositive() {
		while (true) {
			try {
				int intPositive = Integer.parseInt(scanner.next());
				if (intPositive >= 0) {
					return intPositive;
				} else {
					System.err.println("Nhập lại:");
				}

			} catch (Exception e) {
				System.err.println("Nhập lại:");
			}

		}
	}

//	
	public static Float inputFloat() {
		while (true) {
			try {
				return Float.parseFloat(scanner.next());
			} catch (Exception e) {
				System.err.println("Nhập lại:");
			}
		}
	}

	public static Double inputDouble() {
		while (true) {
			try {
				return Double.parseDouble(scanner.next());
			} catch (Exception e) {
				System.err.println("Nhập lại:");
			}
		}
	}

	public static String inputString() {
		while (true) {
			String string = scanner.nextLine().trim();
			if (!string.isEmpty()) {
				return string;
			} else {
				System.err.println("Nhập lại:");
			}
		}
	}

	public static LocalDate inputLocalDate() {
		System.out.println("Nhập theo định dạng yyyy-MM-dd");
		SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
		while (true) {
			String localdate = scanner.next().trim();
			try {
				if (format.parse(localdate) != null) {
					LocalDate lc = LocalDate.parse(localdate);
					return lc;
				}
			} catch (Exception e) {
				System.err.println("Nhập lại:");
			}

		}
	}

}
