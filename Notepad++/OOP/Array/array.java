// create an array and take user input to take array size and elements and print it.

import java.util.Scanner;
public class array{
	  public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
	System.out.print("Enter size of array: ");
	
	int n=input.nextInt();
	int array1[]= new int[n];
	System.out.println("Enter array elements:");
	for(int i=0; i<n; i++)
	{
		array1[i]=input.nextInt();
	}
	System.out.print("Array={ ");
	for(int i=0; i<n; i++)
	{
		System.out.print(array1[i]+	" ");
	}
	System.out.print("}\n");
}
}
	
/*System.out.println("Bus details:");
	Bus bus1= new Bus(100, "Mercedes", 40, "Central Station");
    bus1.display2();
	System.out.println("Truck details:");
    Truck truck1= new Truck(120, "Volvo", 2, true);
    truck1.display3();*/