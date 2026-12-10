package com.vti.frontend;

import com.vti.entity.Xe;

public class Demo15 {
	public static void main(String[] args) {
		Xe car1 = new Xe(160);

		car1.setId(1);
		car1.setName("Civic");
//		car1.setMaxSpeed(160);
		System.out.println(car1.toString());

//		car1.setMaxSpeed(200); // ???

		Xe car2 = new Xe(240);
		car2.setId(2);
		car2.setName("Benley");
		System.out.println(car2.toString());

	}
}
