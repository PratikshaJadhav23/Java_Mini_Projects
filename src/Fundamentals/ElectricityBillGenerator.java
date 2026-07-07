package Fundamentals;

import java.util.Scanner;

public class ElectricityBillGenerator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double val = 0;
		double amount = 0;
		double units;
		System.out.println("Enter electricity units :");
		units = sc.nextDouble();
		if(units <= 100) {
			val = 3.25;
			amount = units * val;
		}else if(units > 100 && units <= 200) {
			val = 5.00;
			amount = units * val;
		}else if(units > 200) {
			val = 7.00;
			amount = units * val;
		}else {
			System.out.println("wrong option");
		}
		if(units >= 0) {
			System.out.println("-------------------------------------------------------------------");
			System.out.println("                        Electricity Bill                           ");
			System.out.println("-------------------------------------------------------------------");
			System.out.println("Units            :   "+ units);
			System.out.println("Amount per unit  :   "+ val);
			System.out.println("Total Amount     :   "+ amount);
			System.out.println("-------------------------------------------------------------------");

		}
		
		sc.close();
	}

}
