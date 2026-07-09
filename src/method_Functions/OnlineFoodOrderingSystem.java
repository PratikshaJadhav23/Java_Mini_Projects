package method_Functions;

import java.util.Scanner;

public class OnlineFoodOrderingSystem {
Scanner sc =  new Scanner(System.in);
int choice, Quantity;
double price,TotalPrice = 0;
void chooseFood() {
	
	System.out.println("----------------------------------------------------------------------------------");
	System.out.println("                               ONLINE OREDER SYSTEM                               ");
	System.out.println("----------------------------------------------------------------------------------");
	System.out.println("Select Choice :");
	System.out.println("1.Pizza     :250.0");
	System.out.println("2.Burger      :120.6");
	System.out.println("3.Fries       :80.9");
	System.out.println("4.Mocktail    :120.0");
	System.out.println("5.Pasta       :220.80");
	choice = sc.nextInt();
	switch(choice) {
	case 1:
		price = 250.0;
		break;
	case 2:
		price = 120.6;
		break;
	case 3:
		price = 80.9;
		break;
	case 4:
		price = 120.0;
		break;
	case 5:
		price = 220.80;
		break;
	default:
		System.out.println("Invalid choice");
	}
	System.out.println("Enter Quantity  :");
	Quantity = sc.nextInt();
	calculateTotal(price , Quantity);
}
void calculateTotal(double price , int Quantity) {
	TotalPrice += price * Quantity ;
	System.out.println("Price will be   :"+ TotalPrice);
}
void printReceipt() {
	System.out.println("-------------------------------------------------------------------------------------");
	System.out.println("----------------------------------ONLINE FOOD BILL-----------------------------------");
	System.out.println("-------------------------------------------------------------------------------------");
	System.out.println("Total Bill     :"+TotalPrice);
	System.out.println("Thank You For Ordering !!");
	System.out.println("Visit Again 😊 ");
	System.out.println("-------------------------------------------------------------------------------------");

}
	public static void main(String[] args) {
		char Choice ;
		OnlineFoodOrderingSystem ofo = new OnlineFoodOrderingSystem();
		do{
			ofo.chooseFood();
			System.out.println("Do you want to order more ?(Y / N) :");
			Choice = ofo.sc.next().charAt(0);
		}
		while(Choice == 'y'  || Choice == 'Y');
		ofo.printReceipt();
		ofo.sc.close();
	}

}
