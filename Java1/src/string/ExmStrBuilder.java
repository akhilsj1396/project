package string;

public class ExmStrBuilder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for String Builder");
		StringBuilder a=new StringBuilder("Hiiii");
		System.out.println(a);
		System.out.println("Length of the string 'a' is "+a.length());
		System.out.println(a.replace(0, 3, "koiiii"));
		System.out.println(a.insert(0, "Hoiiii"));
		System.out.println(a.delete(0, 6));
		System.out.println(a.deleteCharAt(0));
		System.out.println(a.charAt(0));

	}

}
