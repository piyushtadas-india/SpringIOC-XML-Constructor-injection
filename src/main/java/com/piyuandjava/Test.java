package com.piyuandjava;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("piyu.xml");

		
		Student s1 = context.getBean(Student.class); // without type casting
		s1.display();

		

	}
}
