package com.vti.entity;

public class Student<T> {
	private T id;
	private String name;

//	private K name;
	public Student(T id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}

//	public int getId() {
//		return id;
//	}
//
//	public void setId(int id) {
//		this.id = id;
//	}
//
//	public String getName() {
//		return name;
//	}
//
//	public void setName(String name) {
//		this.name = name;
//	}
//
//	public Student(int id, String name) {
//		super();
//		this.id = id;
//		this.name = name;
//	}
//
//	@Override
//	public String toString() {
//		return "Student [id=" + id + ", name=" + name + "]";
//	}

}
