package scanner;

import java.util.Scanner;

public class GdMrng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("\nConcatination of 2 strings\n");
		Scanner str=new Scanner(System.in);
		System.out.println("Enter 1st String :");
		String a=str.nextLine();
		System.out.println("Enter 2nd String :");
		String b=str.nextLine();
		System.out.println(a+" "+b);
		str.close();


	}

}
 