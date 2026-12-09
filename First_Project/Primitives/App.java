package com.First_Project.Primitives;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args)
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("com/First_Project/Primitives/config.xml");
		
		Student st11 = context.getBean("st1",Student.class);
		Student st22 = context.getBean("st2",Student.class);
		Student st33 = context.getBean("st3",Student.class);
		
		System.out.println(st11);
		System.out.println(st22);
		System.out.println(st33);
		
	}

}
