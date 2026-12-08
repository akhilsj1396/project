package string;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("String Methods\n");
		String a="Hiiii";
		String b="Good";
		String s="Good";
		String c="Evening";
		String f="evening";
		String g="Good evening";
		String h="   Good evening  ";
		String x="";
		String z="Akhil";
		String d=new String("Morning");	
		System.out.println(b.concat(c));
		System.out.println("The Length of variable a is: "+a.length());
		System.out.println(d.equals(c));
		System.out.println(c.equalsIgnoreCase(f));
		System.out.println(c.equals(f));
		System.out.println(b.equals(s));
		System.out.println(g.contains(f));
		System.out.println(b.toUpperCase());
		System.out.println(s.toLowerCase());
		System.out.println(g.startsWith(s));
		System.out.println(g.endsWith("g"));
		System.out.println(h.trim());
		System.out.println(h.isEmpty());
		System.out.println(x.isEmpty());
		System.out.println(z.charAt(2));
		System.out.println(z.replace("A", "Ni"));
		System.out.println(b.replace("o", "e"));
	}

}
