package array;

public class SumOfArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Sum of 2 arrays");
		int a[]= {2,4,6,8,10};
		int b[]= {1,3,5,7,9};
		int c[]=new int[5];
		for(int i=0;i<5;i++) {
			c[i]=a[i]+b[i];
			System.out.print(" "+c[i]);
		}
//		for(int i =0;i<5;i++) {
//			System.out.println("arr["+(i+1)+"] = "+c[i]);
//		}

	}

}
