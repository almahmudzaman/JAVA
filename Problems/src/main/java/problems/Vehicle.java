import java.io.*; // import the IO class

class Vehicle {
  protected double max_speed;
  protected String brand;
  protected int number_of_seats;

  public Vehicle(double sp, String b, int s) {
    max_speed = sp;
    brand = b;
    number_of_seats = s;
  }

  public void set_max_speed(double sp) {
    max_speed = sp;
  }
  public double get_max_speed() {
    return max_speed;
  }

  public void set_brand(String b) {
    brand = b;
  }
  public String get_brand() {
    return brand;
  }

  public void set_number_of_seats(int s) {
    number_of_seats = s;
  }
  public int get_number_of_seats() {
    return number_of_seats;
  }
  public void display() {
    System.out.println("Max speed: " + get_max_speed() + " km/h");
    System.out.println("Brand: " + get_brand());
    System.out.println("Seats: " + get_number_of_seats());
  }
}

class Car extends Vehicle {
  private String fueltype;

  public Car(double sp, String b, int s, String f) {
    super(sp, b, s); // call the superclass constructor
    fueltype = f;
  }

  public void set_fueltype(String f) {
    fueltype = f;
  }
  public String get_fueltype() {
    return fueltype;
  }

  public double distance() {
    return 6 * max_speed;
  }
  public void display1() {
    display(); // call the superclass method
    System.out.println("Fuel Type: " + get_fueltype());
    System.out.println("Distance: " + distance());
  }
}

class Bus extends Vehicle {
  private String bus_stand_name;

  public Bus(double sp, String b, int s, String bs) {
    super(sp, b, s); // call the superclass constructor
    bus_stand_name = bs;
  }

  public void set_bus_stand_name(String bs) {
    bus_stand_name = bs;
  }
  public String get_bus_stand_name() {
    return bus_stand_name;
  }

  public double distance() {
    return 6 * max_speed;
  }
  public void display2() {
    System.out.println("Max speed: " + get_max_speed() + " km/h");
    System.out.println("Brand: " + get_brand());
    System.out.println("Seats: " + get_number_of_seats());
    System.out.println("Bus stand name: " + get_bus_stand_name());
    System.out.println("Distance: " + distance());
  }
}

class Truck extends Vehicle {
  private boolean trailer;

  public Truck(double sp, String b, int s, boolean has_trailer) {
    super(sp, b, s); // call the superclass constructor
    trailer = has_trailer;
  }

  public void set_trailer(boolean has_trailer) {
    trailer = has_trailer;
  }
  public boolean get_trailer() {
    return trailer;
  }

  public double distance() {
    return 6 * max_speed;
  }
  public void display3() {
    System.out.println("Max speed: " + get_max_speed() + " km/h");
    System.out.println("Brand: " + get_brand());
    System.out.println("Seats: " + get_number_of_seats());
    System.out.println("Trailer: " + get_trailer());
    System.out.println("Distance: " + distance());
  }
}

public class Main {

public static void main(String[] args) throws IOException {

   Vehicle train = new Vehicle(125.2,"Bangladesh Railway",2500);
   System.out.println("Vehicle details:");
   train.display();

   Car car1 = new Car(72,"Tesla",5,"Patrol");
   System.out.println("\nCar details:");
   car1.display1();

   Bus bus1 = new Bus(100,"Mercedes",40,"Central Station");
   System.out.println("\nBus details:");
   bus1.display2();

   Truck truck1 = new Truck(120,"Volvo",2,true);
   System.out.println("\nTruck details:");
   truck1.display3();
}
}
