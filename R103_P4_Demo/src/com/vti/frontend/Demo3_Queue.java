package com.vti.frontend;

import java.util.LinkedList;
import java.util.Queue;

public class Demo3_Queue {
	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<Integer>();

		queue.offer(1);
		queue.offer(2);
		queue.offer(3);
		queue.offer(4);
		queue.offer(5);

		System.out.println("Queue: " + queue);

		System.out.println("Phần tử đầu tiên: " + queue.peek());
		System.out.println("Queue: " + queue);
		System.out.println("Phần tử đầu hàng đợi: " + queue.element());
		System.out.println("Queue: " + queue);
// Lấy phần tử trong queue ra và xử lý
		System.out.println(queue.poll());
		System.out.println(queue.poll());
		System.out.println("Queue: " + queue);

	}
}
