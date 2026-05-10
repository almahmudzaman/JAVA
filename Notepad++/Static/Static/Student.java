
public class Student {
	public int a; //initialized to zero
	public static int b; //initialized to zero only when class is loaded not for each object created.

	public Student(){
   //Constructor incrementing static variable b
   b++;
  }

   public void showData(){
      System.out.println("Value of a = "+a);
      System.out.println("Value of b = "+b);
   }
//public static void increment(){
//a++;
//}

}
