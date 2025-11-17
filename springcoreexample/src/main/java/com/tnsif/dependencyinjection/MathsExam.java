package com.tnsif.dependencyinjection;


	import org.springframework.context.ApplicationContext;
	import org.springframework.context.support.ClassPathXmlApplicationContext;

	public class MathsExam {

		public static void main(String[] args) {
			
			ApplicationContext con=new ClassPathXmlApplicationContext("beansdi.xml");
			
			//setter injection
			Student Tamil=con.getBean("Tamil",Student.class);
			Student Abi=con.getBean("Abi",Student.class);
			
			Tamil.showInfo();
			Abi.showInfo();
			
			//Constructor injection
			Student1 Anju=con.getBean("Anju",Student1.class);
			Student1 Bhuvi=con.getBean("Bhuvi",Student1.class);
			
			Anju.showInfo();
			Bhuvi.showInfo();
			
		}
	}


