package arrays;

import java.util.Scanner;

public class EmployeeRecordSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n,SearchId;
		System.out.print("enter the number of employees   :");
		n = sc.nextInt();
		int empId[] = new int[n];
		String empName[] = new String[n];
		double[] empSalary = new double[n];
		
		// ENTER EMPLOYEE DATA
		for(int i=0;i<n;i++) {
			System.out.println("Employee number      :"+(i+1));
			System.out.print("enter the employee ID    :");
			empId[i] = sc.nextInt();
			System.out.print("enter employee Name      :");
			empName[i] = sc.next();
			System.out.print("enter employee salary    :");
			empSalary[i] = sc.nextDouble();
		}
		
		//DISPLAY EMPLOYEE LIST
		System.out.println("|     empId    |   empName    |    empSalary   |");
		for(int i=0;i<n;i++) {
			System.out.println("|  "+empId[i]+"  |  "+empName[i]+"  |  "+empSalary[i]+"  |");
		}
		
		// Search employee from list
		boolean found = false;
		System.out.print("Enter the employee ID     :");
		SearchId = sc.nextInt();
		for(int i=0;i<n;i++) {
			if(SearchId == empId[i]) {
				System.out.println("==============================================================================");
				System.out.println("                         Employee Deatails");				
				System.out.println("==============================================================================");
				System.out.println("Employee ID    :"+empId[i]);
				System.out.println("Eployee Name      :"+empName[i]);
				System.out.println("Employee salary    :"+empSalary[i]);
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("The employee not found !!!");
		}
		
		sc.close();
	}

}
