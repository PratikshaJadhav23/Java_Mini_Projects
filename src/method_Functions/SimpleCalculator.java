package method_Functions;

import java.util.Scanner;

public class SimpleCalculator {
int add(int a,int b) {
	int c = a+b;
	return c;
}
int substract(int a,int b) {
	int c = a-b;
	return c;
}
float mult (int a,int b) {
	float c = a*b;
	return c;
}
float div(int a, int b) {
	float c =a/b;
	return c;
}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		SimpleCalculator sc1 = new SimpleCalculator();
		int a,b;
		System.out.println("enter the value of a and b");
		a =sc.nextInt();
		b =sc.nextInt();
		System.out.println("-----------------------------------------------------");
		System.out.println("                    SIMPLE CALCULATOR                ");
		System.out.println("-----------------------------------------------------");
		System.out.println("The value of a                 :"+a);
		System.out.println("The value of b                 :"+b);
		System.out.println("-----------------------------------------------------");
		System.out.println(" Addition                   :"+sc1.add(a, b));
		System.out.println(" Substraction               :"+sc1.substract(a, b));
		System.out.println(" Multiplication             :"+sc1.mult(a, b));
		System.out.println(" Division                   :"+sc1.div(a, b));
		System.out.println("-----------------------------------------------------");
sc.close();	}

}
