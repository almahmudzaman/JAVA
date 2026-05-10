import java.lang.*;
public class Employee extends Member
{
	private String specialization;
	
	public Employee(String name, int age, String phone, String address, double salary, String specialization)
	{
		super(name, age, phone, address, salary); 
		this.specialization = specialization;
	}
	
	public void print1()
	{
		System.out.println("Name="+Name);
		System.out.println("Age="+Age);
		System.out.println("Phone Number="+Phone_number);
		System.out.println("Address="+Address);
		System.out.println("Salary="+Salary);
		System.out.println("Specialization="+specialization);
	}
	
}