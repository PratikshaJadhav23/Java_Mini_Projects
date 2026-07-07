package method_Functions;

import java.util.Scanner;

public class CurrencyConverter {
Scanner sc = new Scanner(System.in);
double currency;
double converterINRtoUSD(double inr) {
	currency = inr / 95.15;
	return currency;
}
double converterINRtoEUR(double inr) {
	double currency = inr / 108.87;
	return currency;
}
double converterINRtoPound(double inr) {
	double currency = inr / 1.95;
	return currency;
}
	public static void main(String[] args) {
		CurrencyConverter cc = new CurrencyConverter();
    double  inr;
    System.out.println("-----------------------------------------------------------");
    System.out.println("                       CURRENCY CONVERTER                  ");
    System.out.println("-----------------------------------------------------------");
    System.out.print("INR        :");
    inr = cc.sc.nextDouble();
    System.out.println("USD        :"+ cc.converterINRtoUSD(inr));
    System.out.println("EUR        :"+ cc.converterINRtoEUR(inr));
    System.out.println("Pound      :"+ cc.converterINRtoPound(inr));
    System.out.println("-----------------------------------------------------------");

	}

}
