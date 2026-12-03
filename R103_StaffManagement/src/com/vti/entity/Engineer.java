package com.vti.entity;

public class Engineer extends Staff implements IStaff {
	private String specialized;

	public Engineer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Engineer(String name, int age, Gender gender, String address, String specialized) {
		super(name, age, gender, address);
		this.specialized = specialized;
	}

	public String getSpecialized() {
		return specialized;
	}

	public void setSpecialized(String specialized) {
		this.specialized = specialized;
	}

	@Override
	public void gotoVTI() {
		// TODO Auto-generated method stub

	}

	@Override
	public void rollup() {
		// TODO Auto-generated method stub

	}

	@Override
	public void other() {
		// TODO Auto-generated method stub

	}

}
