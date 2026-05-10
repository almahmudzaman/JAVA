import java.lang.*;
public class Vehicle
{
    protected double max_speed;
    protected String brand;
    protected int number_of_seats;

    public Vehicle (double sp, String b, int s)
        {
            max_speed=sp;
            brand=b;
            number_of_seats=s;
        }

    public   void set_max_speed(double sp)
        {
            max_speed=sp;
        }
    public    double get_max_speed()
        {
            return max_speed;
        }

    public    void set_brand(String b)
        {
            brand=b;
        }
    public    String get_brand()
        {
            return brand;
        }

    public    void set_number_of_seats(int s)
        {
            number_of_seats=s;
        }
    public    int get_number_of_seats()
        {
            return number_of_seats;
        }
    public    void display()
        {
            System.out.print( "Max speed: " + get_max_speed() + " km/h\n");
            System.out.print( "Brand: " + get_brand() + "\n");
            System.out.print(  "Seats: " + get_number_of_seats() + "\n");
        }
}

 class Car extends Vehicle
{
    private String fueltype;

    public    Car(double sp, String b, int s, String f)  
        {
            super(sp, b, s);
            fueltype=f;
        }

    public    void set_fueltype(String f)
        {
             fueltype=f;
        }
    public    String get_fueltype()
        {
            return  fueltype;
        }

    public    double distance()
        {
            return 6*max_speed;
        }
    public  void  display1()
        {
            display();
            System.out.print ( "Fuel Type: " + get_fueltype() + "\n");
            System.out.print ( "Distance: " + distance() + "\n");
        }
}

 class Bus extends  Vehicle
{
    private String bus_stand_name ;

    public Bus (double sp, String b, int s, String bs) 
        {
                        super(sp, b, s);
            bus_stand_name=bs;
        };

    public    void set_bus_stand_name(String bs)
        {
            bus_stand_name=bs;
        }
    public    String get_bus_stand_name()
        {
            return  bus_stand_name;
        }

    public    double distance()
        {
            return 6*max_speed;
        }
    public  void  display2()
        {
            System.out.print ( "Max speed: " + get_max_speed() + " km/h\n");
            System.out.print ( "Brand: " + get_brand() + "\n");
            System.out.print ( "Seats: " + get_number_of_seats() + "\n");
            System.out.print ( "Bus stand name : " + get_bus_stand_name() + "\n");
            System.out.print ( "Distance: " + distance() + "\n");
        }
}

 class Truck extends  Vehicle
{
    private Boolean  trailer;

    public Truck  (double sp, String b, int s, Boolean  has_trailer)
        {
                        super(sp, b, s);
           trailer=has_trailer;
        }

    public    void set_trailer(Boolean  has_trailer)
        {
            trailer = has_trailer;
        }
    public    Boolean  get_trailer()
        {
            return trailer;
        }

     public   double distance()
        {
            return 6*max_speed;
        }
      public void  display3()
        {
            System.out.print ( "Max speed: " + get_max_speed() + " km/h\n");
            System.out.print ( "Brand: " + get_brand() + "\n");
            System.out.print ( "Seats: " + get_number_of_seats() + "\n");
            System.out.print ( "Trailer: " + get_trailer() + "\n");
            System.out.print ( "Distance: " + distance() + "\n");
        }
}

