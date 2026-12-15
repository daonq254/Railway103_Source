package com.vti.frontend;

import java.util.Stack;

public class Demo2_Stack {
	public static void main(String[] args) {
		Stack<String> studentStack = new Stack<String>();
		studentStack.push("1");
		studentStack.push("2");
		studentStack.push("3");
		studentStack.push("4");
		studentStack.push("5");
		studentStack.push("6");

		System.out.println("Stack: " + studentStack);

//		pop()
//		System.out.println(studentStack.pop());
//		System.out.println(studentStack.pop());
//		System.out.println(studentStack.pop());

//		System.out.println("Stack: " + studentStack);

//		peek(): lấy ra phần tử trên cùng, để xem
//		System.out.println(studentStack.peek());
//		System.out.println(studentStack.peek());
//		System.out.println(studentStack.peek());
//		System.out.println("Stack: " + studentStack);

//		Duyệt qua các phần tử để xem
		for (String student : studentStack) {
			System.out.println(student);
		}
		System.out.println("Stack: " + studentStack);
	}
}
