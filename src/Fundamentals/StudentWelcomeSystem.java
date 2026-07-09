package Fundamentals;

import java.util.Scanner;

public class StudentWelcomeSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int age;
		String name , collegeName;
		System.out.println("Student Data Center");
		System.out.println("Enter your name :");
		name = sc.next();
		System.out.println("Enter your age :");		
		age = sc.nextInt();
		System.out.println("Enter your collegeName :");
        collegeName = sc.next();
        
        System.out.println("Student Details");
        System.out.println("Student Name is :"+name);
        System.out.println("Student Age is :"+age);
        System.out.println(name + "'s College Name is :"+collegeName);
		
sc.close(); 
	}

}
