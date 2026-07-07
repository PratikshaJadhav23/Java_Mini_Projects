package method_Functions;

import java.util.Scanner;

public class BankInterestCalculator {
Scanner sc = new Scanner(System.in);
void showSimpleInterest(float principle,float rate,float year) {
	float SimpleInterest = rate*principle*year;
	System.out.println("the simple interest :"+ SimpleInterest);
}
void ShowCompoundInterest(float principle,float rate,float year) {
	float CompoundInterest = (principle*rate *year);
	System.out.println("the Compound Interest is "+ CompoundInterest);
}
	public static void main(String[] args) {
		float principle, rate, year;
		int ch;
		BankInterestCalculator bic= new BankInterestCalculator();
		System.out.println("----------------------------------------------------");
		System.out.println("             Simple Interest Calculator             ");
		System.out.println("----------------------------------------------------");
		System.out.print("enter the Principal amount :");
		principle = bic.sc.nextFloat();
		System.out.print("enter the rate of interest :");
		rate = bic.sc.nextFloat();
		System.out.print("enter the year             :");
		year = bic.sc.nextFloat();
		System.out.println("Enter your choice");
		System.out.println("1.Simple Interest");
		System.out.println("2.Compound Interest");
		System.out.println("3.Exit");
		ch = bic.sc.nextInt();
		
		switch(ch) {
		case 1 :
			bic.showSimpleInterest(principle, rate, year);
			break;
		case 2 :
			bic.ShowCompoundInterest(principle, rate, year);
			break;
		default :
			System.out.println("Thank you !!");
		}
	}

}
