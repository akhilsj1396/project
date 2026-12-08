package conditionalstatement;

import java.util.Scanner;

public class ifStatement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Conditional Statement");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value/n");
		int value=sc.nextInt();
		if(value>0) {
			System.out.println("Positive Value");
		}else if(value<0) {
			System.out.println("Negative Value");
		}else if(value==0) {
			System.out.println("Zero Value");
		}
		
		
    sc.close();
	}

}
