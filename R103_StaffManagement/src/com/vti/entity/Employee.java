package com.vti.entity;

public class Employee extends Staff implements IStaff {
	private String task;

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Employee(String name, int age, Gender gender, String address, String task) {
		super(name, age, gender, address);
		this.task = task;
	}

	public String getTask() {
		return task;
	}

	public void setTask(String task) {
		this.task = task;
	}

	@Override
	public void gotoVTI() {
		// TODO Auto-generated method stub
		System.out.println("Employee Go to VTI");
	}

	@Override
	public void rollup() {
		// TODO Auto-generated method stub
		System.out.println("Employee Rollup");

	}

	@Override
	public void other() {
		// TODO Auto-generated method stub

	}

}
