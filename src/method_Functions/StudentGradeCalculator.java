package method_Functions;

import java.util.Scanner;

public class StudentGradeCalculator {
	Scanner sc = new Scanner(System.in);
	int marks[] = new int[5];
	int total =0;
	void inputMarks() {
		for(int i= 0;i<=4;i++) {
			System.out.println("Enter the marks of subject {"+i+"}  :");
			marks[i] = sc.nextInt();
		}	
	}
	void showMarks() {
		for(int i=0;i<=4;i++) {
			System.out.println("the marks of suject ["+i+"]   :" + marks[i]);
		}
	}
	void totalMarks() {
		for(int i=0;i<=4;i++) {
			total += marks[i];
		}
		System.out.println("the total marks : "+ total);
		
	}
	void showPercentage(int total) {
		float percentage = total/5;
		System.out.println("the percentage of marks is :"+percentage);
	}
	public static void main(String[] args) {
		StudentGradeCalculator sgc = new StudentGradeCalculator();
		Scanner sc = new Scanner(System.in);
		System.out.println("-----------------------------------------------------------------");
		System.out.println("                     Student Grade Calculator                    ");
		System.out.println("-----------------------------------------------------------------");
		sgc.inputMarks();
		sgc.showMarks();
		sgc.totalMarks();
		sgc.showPercentage(sgc.total);
		System.out.println("-----------------------------------------------------------------");
        sc.close();
	}

}
