package method_Functions;

import java.util.Scanner;

public class NumberUtility {
	Scanner sc = new Scanner(System.in);
	int n;
void isPrime(){
	System.out.print("Enter the number   :");
	n = sc.nextInt();
	if(n%2!=0 && n%3!=0 && n%5!=0 && n%7!=0  && n%9!=0) {
		System.out.println("The number ["+n+"] is prime number");
	}else {
		System.out.println("The number ["+n+"] is not a prime number");
	}
}  
void isPalindrome() {
	System.out.print("Enter the number    :");
	n = sc.nextInt();
	int val = n;
	int rev = 0;
	while(n>0) {
		int n1 = n%10;
		rev = rev*10 + n1;
		n /= 10;
	}
	if(val == rev) {
		System.out.println("the number is Palindrome number");
	}else {
		System.out.println("the number is not a Palindrome number");

	}
}
void isArmstrong() {
	System.out.print("Enter the number");
	n= sc.nextInt();
	int sum =0,value = n;
	while(n>0) {
		int num = n%10;
		sum = sum+num*num*num;
		n /= 10;
	}
	if(sum == value) {
		System.out.println("the number is Armstrong number");
	}else {
		System.out.println("the number is not an Armstrong number");

	}
}
	public static void main(String[] args) {
		NumberUtility nu = new NumberUtility();
		int ch;
		System.out.println("Select number methods  :");
		System.out.println("1.Check Prime Number  ");
		System.out.println("2.Check Palindrome Number  ");
		System.out.println("3.Check Armstrong Number");
		ch = nu.sc.nextInt();
		if(ch == 1) { 
			nu.isPrime();   }
		else if(ch == 2) {  
			nu.isPalindrome();   }
		else if(ch == 3) {
			nu.isArmstrong();
		}else {
			System.out.print("Wrong Choice!!!!");
		}
		
		nu.sc.close();
	}

}
