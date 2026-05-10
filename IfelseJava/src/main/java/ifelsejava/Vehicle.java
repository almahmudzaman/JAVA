import java.lang.*;
public class Vehicle
{
    protected double max_speed;
    protected string brand;
    protected int number_of_seats;

    public Vehicle (double sp, string b, int s)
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

    public    void set_brand(string b)
        {
            brand=b;
        }
    public    string get_brand()
        {
            return brand;
        }

    public    void set_number_of_seats(int s)
        {
            number_of_seats=s;
        }

    /**
     *
     * @return
     */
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
};

 class Car extends Vehicle
{
    private string fueltype;

    public    Car(double sp, string b, int s, string f)  
        {
            super(sp, b, s);
            fueltype=f;
        }

    public    void set_fueltype(string f)
        {
             fueltype=f;
        }
    public    string get_fueltype()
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
};

 class Bus extends  Vehicle
{
    private string bus_stand_name ;

    public Bus (double sp, string b, int s, string bs) 
        {
                        super(sp, b, s);
            bus_stand_name=bs;
        };

    public    void set_bus_stand_name(string bs)
        {
            bus_stand_name=bs;
        }
    public    string get_bus_stand_name()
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
};

 class Truck extends  Vehicle
{
    private bool trailer;

    public Truck  (double sp, string b, int s, bool has_trailer)
        {
                        super(sp, b, s);
           trailer=has_trailer;
        };

    public    void set_trailer(bool has_trailer)
        {
            trailer = has_trailer;
        }
    public    bool get_trailer()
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
};



