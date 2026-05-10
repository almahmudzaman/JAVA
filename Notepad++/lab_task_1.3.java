public class odd_function{
	
		static void range(int a, int b)
		{
			for (int i=a; i<=b; i++)
			{
				if( i%2!=0 )
				{
					System.out.print(i+" ");
				}
			}
		}
	public static void main(String[] args){
		range(10,100);
	}
}