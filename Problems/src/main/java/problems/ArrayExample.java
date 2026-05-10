import java.util.Scanner; // import the Scanner class

public class ArrayExample {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in); // create a Scanner object
    System.out.println("Enter the size of the array: ");
    int size = sc.nextInt(); // read the size from user input
    int[] array = new int[size]; // create an array with the given size
    System.out.println("Enter the elements of the array: ");
    for (int i = 0; i < size; i++) {
      array[i] = sc.nextInt(); // read each element from user input
    }
    System.out.println("The elements of the array are: ");
    for (int i = 0; i < size; i++) {
      System.out.print(array[i] + " "); // print each element
    }
    sc.close(); // close the scanner
  }
}
