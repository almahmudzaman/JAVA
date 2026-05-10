/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package product;

/**
 *
 * @author Sourav
 */
public class Oparator 
{
    public static void main(String[] args) 
    {
                              // unary operator
        int x=65;
        int ans;
        
        ans=-x;
        System.out.println("x= " +x);
        System.out.println("Ans1= " +ans);
        
        System.out.println("x= " +x);
        ans=x++;     
        System.out.println("Ans2= " +ans);
        System.out.println("x= " +x);

        ans=++x;
        System.out.println("Ans3= " +ans);
        
        
        
    }
}
