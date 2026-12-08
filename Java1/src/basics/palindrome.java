package basics;

import java.util.Scanner;

public class palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Check the number entered is palindrome or not\n");
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter the value from user : ");
		int a=obj.nextInt();
		int b=a;
		int rev=0;
		while(a>0) {
			int reminder=a%10;
			rev=rev*10+reminder;
			a=a/10;
		}
		if(b==rev) {
			System.out.println("The entered number is palindrome");
		}else {
			System.out.println("Not a palindrome");
		}

	}

}
