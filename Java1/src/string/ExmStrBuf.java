package string;

public class ExmStrBuf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for string Buffer");
		StringBuffer a = new StringBuffer("Good");
		System.out.println(a.append("Morning"));
		System.out.println(a);
		StringBuilder b=new StringBuilder("Hiiiiii");
		System.out.println(b.append("Hellooooo"));
		System.out.println(b);
		System.out.println("Insert method example");
		System.out.println(a.insert(1, "Helloooo"));
		System.out.println("delete method example");
		System.out.println(a.delete(0, 3));
		System.out.println(a);
		System.out.println("Example for reversing a string");
		StringBuilder c= new StringBuilder("Akhil");
		System.out.println(c.reverse());
		System.out.println("Example for deleting a single character");
		System.out.println(c.deleteCharAt(3));
		System.out.println(c.replace(0,2,"hey"));
		System.out.println(c.length());
		System.out.println(c.charAt(0));

	}

}
