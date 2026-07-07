package Fundamentals;

import java.util.Scanner;

public class ATM_Simulation {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int choice;
    double balance = 500000.23 ;
    boolean continueTransaction = true;
    System.out.println("--------------------------------------------------");
    System.out.println("                  ATM MACHINE                     ");
    System.out.println("--------------------------------------------------");
    
    while(continueTransaction == true) {
    	System.out.println("\n"+"1.Check Balance");
    	System.out.println("2.Deposite Money");
    	System.out.println("3.Withdraw Money");
    	System.out.println("4.Exit");

    	System.out.println("enter your choice");
    	choice = sc.nextInt();
    	switch(choice) {
    	case 1 : 
    		System.out.println("Balance is :"+ balance);
    		break;
    	case 2 :
    		System.out.println("enter the deposite amount");
    		int d_amount = sc.nextInt();
    		balance = balance + d_amount; 
    		System.out.println("Current Balance is :"+balance);
    		break;
    	case 3 : 
    		System.out.println("enter your Withdrawal Amount");
    		int w_amount = sc.nextInt();
    		if(w_amount < balance) {
    			balance = balance - w_amount;
    			System.out.println("Current Amount :"+balance);
    		}else {
    			System.out.println("INSUFFICIENT BALANCE !!!");
    			continueTransaction = false;
    		}
    		break;
    	case 4 :
    		System.out.println("Thank you for using our ATM!!");
    		continueTransaction = false;
    		break;
    		default:
    			System.out.print("Oops!! wrong choice..");
    	}
    }
    sc.close();
	}

}
