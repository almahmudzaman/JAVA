package ifelsejava;
import java.util.Scanner;

public class VowelConsonent {
    public static void main(String[] args){
        
        System.out.print("Enter any character:");
        
        char ch;
        
        Scanner input = new Scanner(System.in);
        ch=input.next().charAt(0);
        
        if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch== 'u')
            
            System.out.print("Vowel");
        else
            System.out.print("Consonent");
       
    }
    
}