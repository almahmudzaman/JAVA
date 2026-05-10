/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package ifelsejava;

import java.util.Scanner;

/**
 *
 * @author Sourav
 */
public class IfelseJava {

    public static void main(String[] args) {
        int x;
        Scanner input = new Scanner (System.in); 
        
        System.out.println("Enter number");
        
        x=input.nextInt();
        
        if(x>0)
        {
            System.out.println("Positive");
        }
        else if(x<0)    
        {
            System.out.println("Negative");
        }
        else 
        {
            System.out.println("Zero");
        }
    }
}
