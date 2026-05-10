import java.lang.*;

public class car1 extends Vehicle1
{
    private String fueltype;

    public    car1(double sp, String b, int s, String f)  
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