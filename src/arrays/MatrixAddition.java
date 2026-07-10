package arrays;

import java.util.Scanner;

public class MatrixAddition {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n , m;
		System.out.print("enter the matrix row value");
		n = sc.nextInt();
		System.out.print("enter the matrix column value");
		m = sc.nextInt();
		int[][] arr1 = new int[n][m];
		int[][] arr2 = new int[n][m];
		int[][] arr3 = new int[n][m];
		// Enter the data
		System.out.print("Enter the matrix data of first Array  \n");
		for(int i=0;i< n;i++) {
			for(int j=0;j<m;j++) {
				System.out.print("enter the value of arr["+i+"] ["+j+"]");
				arr1[i][j] = sc.nextInt();
			}
		}
		System.out.print("Enter the matrix data of first Array  \n");
		for(int i=0;i< n;i++) {
			for(int j=0;j<m;j++) {
				System.out.print("enter the value of arr["+i+"] ["+j+"]");
				arr2[i][j] = sc.nextInt();
			}
		}
		// Display array data
		for(int i=0;i< n;i++) {
			for(int j=0;j<m;j++) {
				System.out.print("\t"+ arr1[i][j]);
			}
			System.out.print("\n");
		}
		System.out.println("\n");
		for(int i=0;i<n;i++) {
			for(int j=0;j<m;j++) {
				System.out.print("\t"+ arr2[i][j]);
			}
			System.out.print("\n");
		}
		
		// ADDITION OD TWO ARRAY
		System.out.println("\n");
		System.out.println("the Addition of two matrix are   ->");
		for(int i=0;i< n;i++) {
			for(int j=0;j<m;j++) {
				arr3[i][j]  = arr1[i][j] + arr2[i][j];
				System.out.print("\t"+ arr3[i][j]);
			}
			System.out.print("\n");
		}
		sc.close();
	}

}
