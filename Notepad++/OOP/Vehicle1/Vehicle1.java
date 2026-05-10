import java.lang.*;

public class Vehicle1
{
    protected double max_speed;
    protected String brand;
    protected int number_of_seats;

    public Vehicle1 (double sp, String b, int s)
        {
            this.max_speed=sp;
            this.brand=b;
            this.number_of_seats=s;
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
