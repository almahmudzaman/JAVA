import java.util.Scanner;
import java.lang.*;

public class string_function
{
	/*String a1="hello";
	String a2= new String("world");
	String a3[]= {"it's", "me"};*/
	public static void main(String [] args){
	
	String a1="hello";
	String a4="world";
	
	String a2= new String("world");
	String a3[]= {"it's", "me"};
	
	//practice obj= new practice();
	
	
    System.out.println(a1);
    System.out.println(a1.toUpperCase());
	System.out.println(a1.length() );
	System.out.println(a1.charAt(4));
	System.out.println(a1.indexOf('o'));
	
    System.out.println(a2);
	System.out.println(a2.equals(a3));
	System.out.println(a2.equals(a4));
	System.out.println(a2.charAt(0));
	System.out.println(a2.charAt(4));
	System.out.println(a2.indexOf('o'));
	System.out.println(a2.indexOf('d'));
			System.out.println(a4.concat(a1));

	for (int i = 0; i < a3.length; i++) {
    System.out.println(a3[i]);
	}
	System.out.println(a1.isEmpty());
		String s7 = a1.substring(0,3);//begin index is inclusive end index is exclusive

    System.out.println(s7);
    System.out.println(a2.compareTo(a4));
    System.out.println(a1.compareTo(a4));
    System.out.println(a4.compareTo(a1));
	
	
	Scanner myObj = new Scanner(System.in);

    System.out.println("Enter name, age and salary:");

    // String input
    String name = myObj.nextLine();

    // Numerical input
    int age = myObj.nextInt();
    double salary = myObj.nextDouble();

    // Output input by user
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Salary: " + salary);

	}
}