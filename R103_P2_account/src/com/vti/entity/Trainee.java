package com.vti.entity;

public class Trainee extends Person {
//	private String name;
//	private int age;
	private String university;

	public Trainee(String name, int age, String university) {
		super(name, age);
		this.university = university;
	}

	public String getUniversity() {
		return university;
	}

	public void setUniversity(String university) {
		this.university = university;
	}

	public void goToVTI_Trainee() {
		super.goToVTI();
		System.out.println("Go To VTI By BUS!!");

	}

	public void showInfo_trainee() {
//		System.out.println("Name: " + super.getName());
		System.out.println("Name: " + super.name);
		System.out.println("Age: " + super.getAge());
		System.out.println("university: " + this.university);
	}
}
