package com.vti.frontend;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Demo10 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		try {
			System.out.println("Nhập vào số thứ 1: ");
			int a = scanner.nextInt();

			System.out.println("Nhập vào số thứ 2:");
			int b = scanner.nextInt();

			System.out.println("Phép chia 2 số là: " + a / b);
		} catch (InputMismatchException e) {
			System.out.println("Dữ liệu bạn nhập vào chưa đúng, không phải là số nguyên");
		} catch (ArithmeticException e) {
			System.out.println("Không thể thực hiện phép chia này");
		} catch (Exception e) {
			System.out.println("Đã xảy ra Exception, hãy kiểm tra lại");
		} finally {
			System.out.println("Đã hoàn thành bước này");
		}

		System.out.println("..........Other Code............");
		System.out.println("..........Other Code............");
		System.out.println("..........Other Code............");

	}
}
