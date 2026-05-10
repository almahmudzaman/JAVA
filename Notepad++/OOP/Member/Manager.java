import java.lang.*; 
public class Manager extends Member
{
	private String department;
	
	public Manager(String name, int age, String phone, String address, double salary, String department)
	{
		super(name, age, phone, address, salary); 
		this. department=department;
	}
	
}