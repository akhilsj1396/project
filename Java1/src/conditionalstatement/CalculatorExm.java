package conditionalstatement;

import java.util.Scanner;

public class CalculatorExm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for Calculator");
		Scanner val=new Scanner(System.in);
		System.out.println("Enter 1st value");
		int dig1=val.nextInt();
		System.out.println("Define Character");
        char oper=val.next().charAt(0);
		System.out.println("Enter 2nd value");
		int dig2=val.nextInt();
	
        
        switch(oper) {
        case '+': System.out.println(dig1+dig2);break;
        case '-': System.out.println(dig1-dig2);break;
        case '*': System.out.println(dig1*dig2);break;
        case '/': System.out.println(dig1/dig2);break;
        }
		

	}

}
