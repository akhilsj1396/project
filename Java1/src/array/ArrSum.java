package array;

public class ArrSum {
	public static void main(String[] args) {
		System.out.println("Sum of the values in Two Dimensional Array\n");
		int a[][]=new int[3][3];
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=i+j;
			}
		}
			for (int k = 0; k < 3; k++) {
	            for (int l = 0; l < 3; l++) {
	                System.out.print(" " + a[k][l]);
	            }
	            System.out.println();
	        }
			System.out.println("\n");
			System.out.println("SUM OF THE ARRAY VALUES\n");
			for(int i=0;i<3;i++) {
				for(int j=0;j<3;j++) {
					sum=sum+a[i][j];
				}
			}
			System.out.println("Sum : "+sum);
	}
}
