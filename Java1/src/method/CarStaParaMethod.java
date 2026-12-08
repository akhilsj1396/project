package method;
import java.util.Scanner;

public class CarStaParaMethod {
	public static void CarPar(String nam,String mod,String col,int num) {
			System.out.println("The name of the car : "+nam);
			System.out.println("The Model of the car : "+mod);
			System.out.println("The Color of the car : "+col);
			System.out.println("The Number of the car : "+num);
	}

	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("Example for Static Parameter Method");
		System.out.println("Enter the number of car details you required:");
		int a=obj.nextInt();
		obj.nextLine();
		for(int i=0;i<a;i++) {
			System.out.println("Enter the name of the Car");
			String name=obj.nextLine();
			System.out.println("Enter the Car Model");
			String model=obj.nextLine();
			System.out.println("Enter the color of the Car");
			String color=obj.nextLine();
			System.out.println("Enter the car number");
			int number=obj.nextInt();
			obj.nextLine();
			CarStaParaMethod.CarPar(name, model, color, number);
		}
		obj.close();
	}
	

}
