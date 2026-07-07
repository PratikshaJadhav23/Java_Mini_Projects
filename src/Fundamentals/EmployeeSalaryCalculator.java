package Fundamentals;

import java.util.Scanner;

public class EmployeeSalaryCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String emp_name;
		int emp_id;
		float emp_salary , HRA , DA , Gross_salary , Tax ,net_salary;
		System.out.println("----------------------------------------------------------------");
		System.out.println("------------------------EMPLOYEE DETAILS------------------------");
		System.out.println("Employee Name");
		emp_name = sc.next();
		System.out.println("Employee ID :");
		emp_id = sc.nextInt();
		System.out.println("Employee Salary :");
		emp_salary = sc.nextFloat();
		System.out.println("----------------------------------------------------------------");
		
		HRA = (emp_salary * 20)/100;
		DA  = (emp_salary * 10)/100;
		Gross_salary = emp_salary + HRA + DA;
		Tax = (Gross_salary * 5)/100;
		net_salary = Gross_salary - Tax;

		System.out.println("===================================================================");
		System.out.println("===========================EMPLOYEE DETAILS========================");
		System.out.println("===================================================================");
		System.out.println("Employee Nmae is    :"+"\t"+ emp_name);
		System.out.println("Employee ID is      :"+"\t"+ emp_id+"\n");
		System.out.println("Employee Salary is  :"+"\t"+ emp_salary);
		System.out.println("HRA (20%)           :"+"\t"+ HRA);
		System.out.println("DA  (20%)           :"+"\t"+ DA);
		System.out.println("Gross Salary        :"+"\t"+ Gross_salary+"\n");
		System.out.println("TAX (5%)            :"+"\t"+ Tax);
		System.out.println("===================================================================");
		System.out.println("Net salary          :"+"\t"+ net_salary);
		System.out.println("===================================================================");
sc.close();
	}

}
