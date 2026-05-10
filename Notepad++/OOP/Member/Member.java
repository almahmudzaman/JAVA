/*Create a class named 'Member' having the following members:
Data members
1 - Nameá
2 - Age
3 - Phone number
4 - Address
5 - Salary
It also has a method named 'printSalary' which prints the salary of the members.
Two classes 'Employee' and 'Manager' inherits the 'Member' class. The 'Employee' and 'Manager' classes have data 
members 'specialization' and 'department' respectively. Now, assign name, age, phone number, address and salary to 
an employee and a manager by making an object of both of these classes and print the same.*/

public class Member
{
	protected String Name;
	protected int Age;
	protected String Phone_number;
	protected String Address;
	protected double Salary;
	
	public Member(String name, int age, String phone, String address, double salary)
	{
		Name= name;
		Age= age;
		Phone_number= phone;
		Address= address;
		Salary= salary;
	}
	
	public void printSalary()
	{
		System.out.println("Salary="+Salary);
	}
	
		public void print()
	{
		System.out.println("Name="+Name);
		System.out.println("Age="+Age);
		System.out.println("Phone Number="+Phone_number);
		System.out.println("Address="+Address);
		System.out.println("Salary="+Salary);
	}
}
	
	