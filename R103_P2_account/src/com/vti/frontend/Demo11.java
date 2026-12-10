package com.vti.frontend;

import java.util.Scanner;

import com.vti.backend.Math;

public class Demo11 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Math math = new Math();

		System.out.println("Nhập vào số thứ 1: ");
		int a = scanner.nextInt();

		System.out.println("Nhập vào số thứ 2:");
		int b = scanner.nextInt();
		try {
			System.out.println("Phép chia 2 số là: " + math.device(a, b));
		} catch (Exception e) {
			// TODO Auto-generated catch block
//			e.printStackTrace();
			System.out.println("Không thể thực hiện phép chia này!!");
			System.out.println("Không thể thực hiện phép chia này!!");
			System.out.println("Không thể thực hiện phép chia này!!");
			System.out.println("Không thể thực hiện phép chia này!!");
			System.out.println("Không thể thực hiện phép chia này!!");
			System.out.println("Không thể thực hiện phép chia này!!");

			e.printStackTrace();

		}

	}
}
