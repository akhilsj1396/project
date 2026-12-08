package basics;

import java.util.Scanner;

public class NumRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Print the reverse of a number\n");
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter the value to reverse: ");
		int a=obj.nextInt();
		int b=a;
		int rev=0;
		while(a>0) {
			int reminder=a%10;
			rev=rev*10+reminder;
			a=a/10;
		}
		System.out.println("The reversed value is "+rev);
//		System.out.println(a);
		
		if(b==rev) {
			System.out.println("The No is palindrome");
		}else {
			System.out.println("Not a palindrome");
		}

	}

}
