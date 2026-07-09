package arrays;

import java.util.Scanner;

public class StudentResultManagement {
	void selectGrade(double avg) {
		if(avg >=90 && avg <= 100) {
			System.out.println("the grade is A");
		}else if(avg >=80 && avg < 90) {
			System.out.println("the grade is B");
		}else if(avg >=70 && avg < 80) {
			System.out.println("the grade is C");
		}else if(avg >=60 && avg < 70) {
			System.out.println("the grade is D");
		}else if(avg >=50 && avg < 60) {
			System.out.println("the grade is E");
		}else if(avg >=40 && avg < 50) {
			System.out.println("the grade is F");
		}else if(avg < 40) {
			System.out.println("FAIL");
		}
	}

	public static void main(String[] args) {
		StudentResultManagement srm = new StudentResultManagement();
		Scanner sc = new Scanner(System.in);
		int marks[] = new int[7];
		int total = 0 , highest=0 ;
		double avg;
		System.out.println("------------------------------------------------------------------------------------");
		System.out.println("                             STUDENT RESULT MANAGEMENT                              ");
		System.out.println("------------------------------------------------------------------------------------");
		System.out.println("Enter the marks of 7 subjects");
		for(int i=0;i<=6;i++) {
			System.out.print("enter the "+(i+1)+" subject's mark    :");
			marks[i] = sc.nextInt();
		}
		for(int i=0;i<=6;i++) {
			System.out.println("enter the "+(i+1)+" subject's mark is  :"+marks[i]);
		}
		for(int i=0;i<=6;i++) {
			total += marks[i];
		}
		System.out.println("the total marks is            :"+total);
		for(int i=0;i<=6;i++) {
			if(highest < marks[i]) {
				highest = marks[i]; 
			}
		}
		System.out.println("The highest marks is           :"+highest);
		
		avg = total/5;
		srm.selectGrade(avg);
     sc.close();
	}

}
