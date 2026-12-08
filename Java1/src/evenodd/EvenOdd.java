package evenodd;

import java.util.Scanner;

public class EvenOdd {
	public static void main(String[] args) {
		System.out.println("Check whether the number is odd or even\n");
		Scanner value=new Scanner(System.in);
		System.out.println("Enter a value\n");
		int number=value.nextInt();
		if(number%2==0) {
			System.out.println("Even number");
		}else {
			System.out.println("Odd Number");
		}
		value.close();
	}

}
