package arrays;

import java.util.Scanner;

public class DuplicateNumberFinder {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n;
		System.out.print("enter the array length  :");
		n= sc.nextInt();
		int arr[] = new int[n];
		// Input Array data
		for(int i=0;i<arr.length;i++) {
			System.out.print("enter the number   :");
			arr[i] = sc.nextInt();
		}
		// Display Array
		for(int i=0;i<arr.length;i++) {
			System.out.print("    "+arr[i]);
		}
		
		//find Duplicate
		for(int i = 0 ; i<(arr.length-1) ; i++) {
			for(int j=(i+1);j<arr.length;j++) {
				if(arr[i] == arr[j]) {
					System.out.println("\n----------------------------------------------------------------------");
					System.out.println("the Duplicate number is  :"+ arr[i]);
				}
			}
		}
	sc.close();	
	}

}
