package scanner;

import java.util.Scanner;

public class ScannerExm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         System.out.println("\nArea of the triangle\n");
         Scanner s=new Scanner(System.in);
         System.out.println("Enter a number");
         int a=s.nextInt();
         System.out.println("Enter second number");
         int b=s.nextInt();
         int area=(a*b)/2;
         System.out.println(area);
        		 
	}

}
