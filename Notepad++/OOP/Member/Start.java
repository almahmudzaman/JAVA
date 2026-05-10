public class Start
{public static void main(String [] args)
	{
		Employee e1= new Employee("Bijoy Rahman",54,"01545844461","Chandra,Gazipur",44500,"Accountant");
		e1.print1();
		
		Manager m1= new Manager("Mohmammad Zia", 40, "01745446554","Vagha,Faridpur", 110000.00, "Management");
		m1.print();
		m1.printSalary();

	}
	
}