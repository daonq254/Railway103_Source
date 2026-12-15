package com.vti.frontend;

import java.util.Scanner;

import com.vti.utils.ScannerUtils;

public class Demo16 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Mời bạn nhập vào tên của bạn");

//		nt age = scanner.nextInt();
		String name = ScannerUtils.inputString();

		System.out.println("Tên của bạn là: " + name);
	}
}
