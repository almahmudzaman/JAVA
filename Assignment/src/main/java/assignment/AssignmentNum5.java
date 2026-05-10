/*
 * valid voter program using if,else 
 * step 1: ask for a person age
 * step 2: if age is equal or more than 18 than print valid voter
 * step 3: else print invalid voter
 */
package assignment;

import java.util.Scanner;

public class AssignmentNum5 {
    public static void main(String[] args) {
        int age;
        Scanner input = new Scanner (System.in);
        System.out.print("Person Age= ");
        age=input.nextInt();;
        
        if (age>=18)
        {
            System.out.println("Valid Voter");
        }
        
        else
        {
            System.out.println("Invalid voter");
        }
      
    }
}
