package com.vti.backend;

public class Math {
	private static int other;

//	Hàm tính phép cộng
	public static int sum(int a, int b) {

		int result = a + b + other;

		return result;
	}

//	Hàm tính phép trừ
	public static int minus(int a, int b) {
		return a - b;
	}

//	Hàm tính phép chia
	public static float device(int a, int b) throws Exception {
//		try {
//			float result = a / b;
//			return result;
//		} catch (Exception e) {
//			System.out.println("Dữ liệu không đúng");
//		}
//		return 0;
		try {
			float result = a / b; // Exeption
			return result;
		} catch (Exception e) {
			throw new Exception();
		}

	}
}
