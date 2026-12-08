package method;

import java.util.Scanner;

public class carExm {
	public static void car(String nam,String mod,String col) {
		System.out.println("\nThe Name of the car is : "+nam);
		System.out.println("The Model of the car is : "+mod);
		System.out.println("The Color of the car is : "+col);
	}

	public static void main(String[] args) {
		Scanner a=new Scanner(System.in);
		System.out.println("Type the name of the 1st car");
		String b=a.nextLine();
		System.out.println("Type the Model of the 1st car");
		String c=a.nextLine();
		System.out.println("Type the Color of the 1st car");
		String d=a.nextLine();
		carExm.car(b,c,d);
		System.out.println("\nType the name of the 2nd car");
		String e=a.nextLine();
		System.out.println("Type the Model of the 2nd car");
		String f=a.nextLine();
		System.out.println("Type the Color of the 2nd car");
		String g=a.nextLine();
		carExm.car(e,f,g);
		
}

}
