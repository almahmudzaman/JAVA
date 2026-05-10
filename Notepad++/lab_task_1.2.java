import java.util.Scanner;

public class num_of_even_odd{
	public static void main(String[] args){
		
		int even=0, odd=0;
		Scanner input = new Scanner(System.in);
		int[] A= new int[10];
		
					System.out.println("Enter elements:");
		for (int i=0; i<10; i++)
		{
			A[i]=input.nextInt();
		}
					
		for (int i=0; i<10; i++)
		{
			if (A[i]%2==0)
			{
				even++;
			}
		}
					
		for (int i=0; i<10; i++)
		{
			if (A[i]%2!=0)
            {
                odd++;
            }
		}
		
		System.out.println(even+" even numbers");
		System.out.println(odd+" odd numbers");
	}
}