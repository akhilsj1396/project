package array;

import java.util.Scanner;

public class oneDimArrSca {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for array");
		int a[]=new int[10];
//		Scanner obj = new Scanner(System.in);
		for(int i=0;i<10;i++) {
			a[i]=i;
		}
		for(int i=0;i<10;i++) {
			System.out.println(a[i]);
		}
		System.out.println("Program Ends");

	}

}
