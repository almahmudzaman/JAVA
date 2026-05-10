import java.lang.*;
public class Person{
	private String name;
	private int age;
	protected String gender;
	
	public Person(String name, int age, String gender)
	{
		this.name=name;
		this.age=age;
		this.gender=gender;
	}
	
	public void showinfo()
	{
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Gender: "+gender);
	}
};

class Student extends Person
{
	private String Student_id;
	protected double Cgpa;
	public String depertment;
	
	public Student (String name,int age, String gender,String id, double Cgpa, String depertment)
	{
		super(name,age,gender);
		Student_id=id;
		this.Cgpa=Cgpa;
		this.depertment=depertment;
	}
	
	public void showStinfo()
	{
		showinfo();
		System.out.println("CGPA: "+Cgpa);
		System.out.println("Depertment: "+depertment);
	}
};

class Teacher extends Person
{
	private int Salary;
	private String employee_id;
	private String faculty;

	public Teacher(String name, int age, String gender)
	{
		super(name,age,gender);
	}
	public void set_salary(int s)
	{
		this.Salary = s;
	}
	public void set_employee_id(String i)
	{
		this.employee_id=i;
	}
	public void set_faculty(String f)
	{
		this.faculty=f;
	}
	
	public int get_salary()
	{
		return Salary;
	}
	public String get_employee_id()
	{
		return employee_id;
	}
	public String get_faculty()
	{
		return faculty;
	}
};

class Office extends Person
{
	private int workingHour;
	private int overtime;
	
	/*public Office()
	{
		super();
		System.out.println("Empty constructor.");
	}*/
	public Office(String name, int age, String gender, int workingHour, int overtime)
	{
		super(name,age,gender);
		this.workingHour=workingHour;
		this.overtime=overtime;
	}
	public int payment()
	{
		int pay;
		pay=(workingHour*8)+(overtime*2000);
		return pay;
	}
	
	public void showOfinfo()
	{
		showinfo();
		System.out.println("Working Hour: "+workingHour);
		System.out.println("Overtime: "+overtime);
		System.out.println("Payment:"+payment());
	}
};
