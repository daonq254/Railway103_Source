package com.vti.entity;

public final class Xe {
	private int id;
	private String name;
	private final int maxSpeed;

	public Xe(int id, String name, int maxSpeed) {
		super();
		this.id = id;
		this.name = name;
		this.maxSpeed = maxSpeed;
	}

	public Xe(int maxSpeed) {
		super();
		this.maxSpeed = maxSpeed;
	}

	public final void other_Function() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getMaxSpeed() {
		return maxSpeed;
	}

//	public void setMaxSpeed(int maxSpeed) {
//		this.maxSpeed = maxSpeed;
//	}

	@Override
	public String toString() {
		return "Xe [id=" + id + ", name=" + name + ", maxSpeed=" + maxSpeed + "]";
	}

}
