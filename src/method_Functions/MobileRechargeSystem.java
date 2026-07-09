package method_Functions;

import java.util.Scanner;

public class MobileRechargeSystem {
	int choice, GST=20;
	double plan , TotalPrice ,GSTPrice;
void selectPlan() {
	Scanner sc = new Scanner(System.in);
	System.out.println("Select your plan  :");
	System.out.println("1.30 days with talktime              :798");
	System.out.println("2.28 days without talktime           :55");
	System.out.println("3.one day without Talktime (1.5GB)   :26");
	System.out.println("4.2 day without Talktime (2GB)       :23");
	System.out.println("5.3 day without Talktime (6GB)       :48");
	System.out.println("6.1 day without Talktime(unlimited)  :49");
	System.out.println("6.30 days (1.5 GB/day)               :208");
	choice = sc.nextInt();
	switch(choice) {
	case 1:
		plan = 798.00;
		break;
	case 2:
		plan = 55.00;
		break;
	case 3:
		plan = 26.00;
		break;
	case 4:
		plan = 23.00;
			break;
	case 5:
		plan = 48.00;
		break;
	case 6:
		plan = 49.00;
		break;
	case 7:
		plan = 208.00;
		break;
		default :
			System.out.println("Invalid Choice !!!");
	}
}
void CalculateGST() {
	GSTPrice = (plan*GST)/100;
	TotalPrice = plan + GSTPrice ;
}
void PrintReceipt() {
	System.out.println("---------------------------------------------------------------------------");
	System.out.println("-------------------------Mobile Recharge Bill------------------------------");
	System.out.println("---------------------------------------------------------------------------");
	System.out.println("Selected Plan         :"+plan);
	System.out.println("GST                   :"+GSTPrice);
	System.out.println("---------------------------------------------------------------------------");
	System.out.println("Total Price           :"+TotalPrice);
	System.out.println("---------------------------------------------------------------------------");

}
	public static void main(String[] args) {
		MobileRechargeSystem mrs = new MobileRechargeSystem();
		mrs.selectPlan();
		mrs.CalculateGST();
		mrs.PrintReceipt();
		
	}
}
