package student;
import java.util.Scanner;

public class EligibleOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.out.println("Check whether the candidate is eligible or not\n");
       Scanner val=new Scanner(System.in);
       System.out.println("Enter age\n");
       int age=val.nextInt();
       if(age>=18) {
    	   System.out.println("Eligible");
       }else {
    	   System.out.println("Not eligible");
       }
       val.close();
	}

}
