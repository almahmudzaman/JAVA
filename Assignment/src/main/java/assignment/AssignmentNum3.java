xxpackage assignment;

import java.util.Scanner;

public class AssignmentNum3 
{
    public static void main(String[] args) 
    {
        int id;
        String title;
        double price;
        String description;
        String category;
        
        Scanner id1= new Scanner(System.in);
        Scanner title1= new Scanner(System.in);
        Scanner price1= new Scanner(System.in);
        Scanner description1= new Scanner(System.in);
        Scanner category1= new Scanner(System.in);
        
        System.out.println("Enter ID:  ");
        id=id1.nextInt();
        System.out.println("Enter Title:  ");
        title=title1.nextLine();
        System.out.println("Enter Price:  ");
        price=price1.nextDouble();
        System.out.println("Enter Description:  ");
        description=description1.nextLine();
        System.out.println("Enter Category:  ");
        category= category1.nextLine();
        
                System.out.println("ID:  "+id);
                System.out.println("Title:  "+title);
                System.out.println("Price:  "+price);
                System.out.println("Description:  "+description);
                System.out.println("Category:  "+category);

    }
}
