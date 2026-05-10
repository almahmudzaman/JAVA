 package product;
 
import java.util.Scanner;   // Scanner is a class which is under util Package
/**
 *
 * @author Sourav
 */
public class Personal_Information 
{
    public static void main(String[] args) // shortcut  -->> type1: psvm, type2: Tab
    {
               /* /*System.out.println("");         //  shortcut  -->> type1: sout, type2: Tab*/

        System.out.println("Name: Al-Mahmud Zaman \"Sourav\" \nID: 22-49497-3 \tSeason:2022-2023" ); 
                    //
        
        int marks = 92 ;            //dynamic initialization
        String subject ="Introduction to Electrical Circuit";
        
        float convert_f= 54.5f;    // float type data formate --> 20.3f (f=float)
        double convert_m=36.4;  // double type data formate --> 20.3 (only digit)
    	
        System.out.print("Subject = ");  // print use to print something
    
        System.out.println(subject);  // println use not only print something but also creat a newline
        
        System.out.print("Marks = ");
        System.out.println(marks); // variable print
        
        System.out.println("Subject \t\t\t\t\t Marks" );
        System.out.print(subject );
        System.out.print("\t\t  " );
        System.out.println(marks );

        System.out.println("Final Term Marks: "+convert_f); //
        System.out.println("Mid Term Marks: "+convert_m);
        
        
        String sub="Introduction to Programming";
        
        int mark;
        mark=88;
        
                                   // printf use for formate spacifier [System.out.printf("% data type", variable name)]
                                                
        System.out.printf("Subject : %s\n", sub);
        System.out.printf("Markks : %d\n",mark);  
        
   /* 
                        formate spacifier
            data type                   symbol
              String                        %s
              int                              %d
         double/float                     %f (%.nf == output show n number of digit after (.)
             bool                             %b
        Character                          %c        
   */
    
        // user input
        
        Scanner input = new Scanner (System.in);  //Scanner is a class that need to take user input
                                                                                       // input a variable. It's name is not fixed
        String s;
        
        System.out.print("Enter the subject name: ");
        
                 /*  s = input.next();                               
                                                    // input.next() will accept first word . So if the user input is one word then this use.
                                                    // input.nextLine() if the user input is multipul word then this use.
                 */
         
        s = input.nextLine();
        System.out.println("Subject : "+s);
        
        Scanner input1 = new Scanner (System.in);
        int ma;
        System.out.print("Enter the marks of the subject : ");
        ma = input1.nextInt();
        System.out.println("Marks : "+ma);

          
        /*
                                       Arithmetic Operators
Arithmetic operators are used to perform common mathematical operations.

Operator	Name                            Description	
+	Addition                Adds together two values                       x + y	
-	Subtraction          Subtracts one value from another            x - y	
*	Multiplication          Multiplies two values                              x * y	
/	Division                Divides one value by another                    x / y	
%	Modulus               Returns the division remainder                x % y	
++	Increment           Increases the value of a variable by 1          ++x	
--	Decrement           Decreases the value of a variable by 1        --x
      
        */

            int x = 5;
              x ^= 2;
             System.out.println(x);
    }
}

