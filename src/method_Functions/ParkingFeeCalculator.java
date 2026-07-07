package method_Functions;

import java.util.Scanner;

public class ParkingFeeCalculator {
	Scanner sc = new Scanner(System.in);
	int hours ,entryTime ,exitTime;
	double fees = 20.10, totalFees;
	void calculateHours(int entryTime , int exitTime) {
		hours = exitTime - entryTime;
		System.out.println("Hours                : "+hours);
	}
	void calculateFees() {
		System.out.println("Fees per Hour        :"+fees);
		totalFees = fees * hours; 
		System.out.println("Total Parking Fees   :"+totalFees);
	}
	public static void main(String[] args) {
		ParkingFeeCalculator pfc = new ParkingFeeCalculator();
		int entryTime ,exitTime;
		System.out.println("Enter the Entry Time :");
		entryTime = pfc.sc.nextInt();
		System.out.println("Enter the Exit Time  :");
		exitTime = pfc.sc.nextInt();
		System.out.println("-------------------------------------------------");
		System.out.println("------------ Parking Fees Calculator ------------");
		System.out.println("-------------------------------------------------");
		pfc.calculateHours(entryTime, exitTime);
		pfc.calculateFees();
		System.out.println("-------------------------------------------------");

	}

}
