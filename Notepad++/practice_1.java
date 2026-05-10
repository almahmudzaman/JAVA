import java.util.Scanner;

public class practice_1
{
	public static void main(String[] args)
	{
		int x,y;
		System.out.print("Enter the coordinate points: ");
		
		Scanner point1 = new Scanner(System.in);
		Scanner point2 = new Scanner(System.in);
		
		x=point1.nextInt();
		y=point2.nextInt();

		System.out.print("The coordinate point("+x);
		System.out.print(","+y);
		System.out.print(") lies in the ");
		if(x>0 && y>0)
		{
			System.out.println("First coordinate.");
		}
		else if (x<0 && y>0)
		{
			System.out.println("Second coordinate.");
		}
		else if (x<0 && y<0)
		{
			System.out.println("Third coordinate.");
		}
		else
        {
			System.out.println("Forth coordinate.");
        }
	}
}