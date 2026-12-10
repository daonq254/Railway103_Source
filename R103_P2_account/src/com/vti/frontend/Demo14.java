package com.vti.frontend;

import com.vti.backend.Math;

public class Demo14 {
	public static void main(String[] args) {
		int a = 10;
		int b = 5;

//		Math math1 = new Math();
//
//		System.out.println(math1.sum(a, b));
//		System.out.println(math1.minus(a, b));

		System.out.println("-------Static----------");
		System.out.println(Math.sum(a, b));

		System.out.println(Math.minus(a, b));
		other_function1();
	}

	public static void other_function1() {

//
//
	}
}
