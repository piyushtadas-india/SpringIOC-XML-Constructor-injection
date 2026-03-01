package com.piyuandjava;

public class Student {
	// How to Initialize Value in Spring
   private	int id;
   private String name;
   private String address;
   

	public Student(int id, String name, String address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	void display() {
		System.out.println("ID          :" + id);
		System.out.println("NAME        :" + name);
		System.out.println("ADDRESS     :" + address);
		System.out.println("--------------------------------");
	}




}
