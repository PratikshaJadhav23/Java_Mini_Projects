package Fundamentals;

import java.util.Scanner;

public class BankInterestCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int ch;
		do {
			System.out.print("=============================================================");			
			System.out.print("                     INTEREST CALCULATOR                     ");
			System.out.print("=============================================================");
			System.out.print("1.Simple Interest");
			System.out.print("2.Compound Interest");
			System.out.print("3.Exit");
			System.out.println("Enter you choice");
			ch = sc.nextInt();
			switch(ch) {
			case 1:
				double principle,rate,year;
				System.out.println("enter the Principle Amount");
				principle = sc.nextDouble();
				System.out.println("enter the Rate of Interest");
				rate = sc.nextDouble();
				System.out.println("enter the year");
				year = sc.nextDouble();
				double SimpleInterest = principle * rate * year;
				System.out.println("Simple Interest :   "+ SimpleInterest);
				break;
			}
		}
		while(ch >= 3);
		sc.close();
	}

}
