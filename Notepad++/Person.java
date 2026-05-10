public class Person
{
	private int id;
	private String name;
	
	public Person()
	{}
	public Person(int i, String n)
	{
		this.id=i;
		this.name =n;
	}
	public void showinfo()
	{
		System.out.println("Name:"+name);
		System.out.println("ID:"+id);
	}
	
	public static void main(String[] args)
	{
		Person p1= new Person(1001,"Rahim");
		p1.showinfo();
		Person p2= new Person();
		p2.showinfo();

	char A="h";
	int n=(int)A;
			System.out.println(A);
		System.out.println(n);

	}
}