
 /*
 * Digit spelling program using if,else if, else
 * step 1: ask for a digit between 0-9
 * step 2: check the digit and print it by spelling. example if user input is 0 then print Zero
 * step 3: if the digit is not among 0-9 then print Invalid digit
 */
package assignment;
import java.util.Scanner;

public class AssignmentNum6 {
  public static void main(String[] args) {
    
      Scanner input = new Scanner (System.in);
      int n;
      
      System.out.println("Please enter any digit between 0-9");
      
      n=input.nextInt();
            
      if (n==0)
      System.out.println("Zero");
      
      else if (n==1)
      System.out.println("One");
      
      else if (n==2)
      System.out.println("Two");
      
      else if (n==3)
      System.out.println("Three");
      
      else if (n==4)
      System.out.println("Four");
      
      else if (n==5)
      System.out.println("Five");
      
      else if (n==6)
      System.out.println("Six");
      
      else if (n==7)
      System.out.println("Seven");
      
      else if (n==8)
      System.out.println("Eight");
              
      else if (n==9)
      System.out.println("Nine");
      
      else
      System.out.println("Invalid Input. Please enter digit between 0-9");
      
  }
}

