package array;

public class TwoDimArrMethodExm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Example for Two dimensional Array Method\n");
		int a [][]= {{1,2,3},{4,5,6}};
		System.out.println(a[1][0]);
		System.out.println(a[0][2]);
		System.out.println("\n");
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(" "+a[i][j]);
			}
		}
}
}
