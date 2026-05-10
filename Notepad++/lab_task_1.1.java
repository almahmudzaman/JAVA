import java.util.Scanner;

public class print_reverse{
	public static void main(String[] args){
		
		Scanner input = new Scanner(System.in);
		int[] A= new int[10];
		
					System.out.println("Enter elements:");
		for (int i=0; i<10; i++)
		{
			A[i]=input.nextInt();
		}
					System.out.println("Output:");
		for (int i=0; i<10; i++)
		{
			System.out.print(A[i]+" ");
		}
					System.out.println("\n");
		for (int i=9; i>=0; i--)
		{
			System.out.print(A[i]+" ");
		}
	}
}
	