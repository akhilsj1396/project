package method;

public class staticMethods {
	
	public static void print() {
		System.out.println("Example for Static Default Method");
		System.out.println("Hello");
	}
	public static void display(int num) {
		System.out.println("Exampole for Static Parameter Method");
		System.out.println("The number is : "+num);
	}

	public static void main(String[] args) {
		staticMethods.print();
		staticMethods.display(22);
	}

	

}
