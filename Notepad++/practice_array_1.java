import java.util.Scanner;

public class practice_array_1{
	public static void main(String[] args){
		
				Scanner input = new Scanner(System.in);

		int n,m,o;
		System.out.print("Enter size of A=");
		Scanner m1 = new Scanner(System.in);
		m= m1.nextInt();
		
		System.out.print("\nEnter size of B=");
		Scanner n1 = new Scanner(System.in);
		n= n1.nextInt();
		
		o=m+n;
		
		int[] A= new int[m];
		int[] B= new int[n];
		int[] M= new int[o];
			System.out.println("Enter the array A elements:");
		for (int i=0; i<m; i++)
		{
			A[i]=input.nextInt();
		}
					System.out.println("Enter the array B elements:");

		for (int i=0; i<n; i++)
		{
			B[i]=input.nextInt();
		}
		
				System.out.print("\nA["+m+"]=");

		for (int i=0; i<m; i++)
		{
			System.out.print(" "+A[i]);
		}
				System.out.print("\nB["+n+"]=");

		for (int i=0; i<n; i++)
		{
			System.out.print(" "+B[i]);
		}
		
		for (int i=0; i<m; i++)
		{
			M[i]=A[i];
		}
		for (int i=0; i<n; i++)
		{
			M[m+i]=B[i];
		}
		
				System.out.print("\nM["+n+"]=");
		
		for (int i=0; i<o; i++)
		{
			System.out.print(" "+M[i]);
		}
		
		
	}
}