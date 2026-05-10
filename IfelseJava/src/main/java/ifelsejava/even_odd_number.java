/*
 */

package ifelsejava;

import java.util.Scanner;

public class even_odd_number {
    public static void main(String[] args) {
        
        double x;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number:");
        x= input.nextDouble();
        
        if (x%2==0)
        {
            System.out.println("Even");
        }
        else
        {
            System.out.println("Odd");
        }
    }
    
}
