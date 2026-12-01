package com.vti.entity;

public class Mentor extends Person {
//	private String name;
//	private int age;
	private int yearsOfExperience;
	private String company;

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		this.yearsOfExperience = yearsOfExperience;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public void goToVTI_Mentor() {
		System.out.println("Go To VTI By Car!!");

	}

}
