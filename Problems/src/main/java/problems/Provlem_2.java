//Temperature converter

package problems;

import java.util.Scanner;

public class Provlem_2 
{
    public static void main(String[] args) 
    {        
        Scanner input = new Scanner(System.in);
        
        char Convert = 0;
        System.out.print("Select the Converter: ");
        Convert= input.next().charAt(Convert);        
       
        double Temperature;
        System.out.print("Enter Temperature: ");
        Temperature= input.nextInt();
        
        switch (Convert)
        {
            case 'C' -> {
                 double New_tem= (((Temperature/5)*9)-32);
                 System.out.println("Fahrenheit Temperature of the given Celsius Temperature is "+New_tem);
            }
            
            case 'F' -> {
                 double New_tem= (((Temperature-32)/9)*5);
                 System.out.println("Celsius Temperature of the given Fahrenheit Temperature is "+New_tem);
            }
        }
    }
}
