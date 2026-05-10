import java.lang.*;

public class main
{public static void main(String[] args)
	{
	//		Account a2 = new Account(22222222, "OOP1 C", 3500.0);
	System.out.println("Vehicle details:");
    Vehicle train = new Vehicle(125.2,"Bangladesh Railway", 2500);
    train.display();
	
    System.out.println ("Car details:");
    Car car1= new Car(72.0, "Tesla", 5, "Patrol");
    car1.display1();
	
    System.out.println("Bus details:");
	Bus bus1= new Bus(100.3, "Mercedes", 40, "Central Station");
    bus1.display2();
	
	System.out.println("Truck details:");
    Truck truck1= new Truck(120.1, "Volvo", 2, true);
    truck1.display3();

}
}