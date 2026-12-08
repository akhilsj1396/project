package array;

import java.util.Scanner;

public class SumOfTwoMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for creating new matrix with the help of 2 matrixes\n");
		Scanner obj=new Scanner(System.in);
		System.out.println("Rows and Columns for Matrix\n");
		System.out.println("Enter the number of rows required:");
		int a=obj.nextInt();
		System.out.println("Enter the number of columns required:");
		int b=obj.nextInt();
		int arr1[][]=new int[a][b];
		
		
		int arr2[][]=new int[a][b];
		int arr3[][]=new int[a][b];
		System.out.println("Enter the values for the 1st Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr1[i][j]=obj.nextInt();
			}
		}
		System.out.println("\nThe 1st Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(" "+arr1[i][j]);
			}
			System.out.println();
		}
		System.out.println("Enter the values for the 2nd Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr2[i][j]=obj.nextInt();
			}
		}
		System.out.println("\nThe 2nd Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(" "+arr2[i][j]);
			}
			System.out.println();
		}
		System.out.println("\nNew Matrix");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr3[i][j]=arr1[i][j]+arr2[i][j];
				System.out.print(" "+arr3[i][j]);
			}
			System.out.println();
			
		}
		

	}

}
