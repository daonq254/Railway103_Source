package com.vti.frontend;

import com.vti.entity.Math;

public class Demo2 {
	public static void main(String[] args) {
		Math math = new Math();
		int x = 10;
		int y = 20;

		int sum = math.sum(x, y);
		System.out.println("Sum: " + sum);

		float f1 = 4.3f;
		float f2 = 5.6f;
		float sum_float = math.sum(f1, f2);
		System.out.println("Sum Float: " + sum_float);

		System.out.println(math.sum(3.4f, 5.7f, 9.8f));
	}
}
