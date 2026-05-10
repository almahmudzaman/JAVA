/*import java.lang.*;

{
    System.out.println("Person details--");
    Person p1=new Person("Rahul",25,"Male");
    p1.showinfo();

    System.out.println("\nStudent details--");
    Student p2=new Student("Mazid",35,"Male",3.87,"Business");
    p2.showStdinfo();

    System.out.println("\nTeacher details--");
    Teacher p3=new Teacher("Joti",22,"Female");
    p3.set_Salary(25000);
    p3.set_employee_id(20145);
    p3.set_faculty("CSE");
    p3.showinfo();
	System.out.println("Salary: "+p3.get_salary());
	System.out.println("Employee ID: "+p3.get_employee_id());
	System.out.println("Faculty: "+p3.get_faculty());


    System.out.println("\nOfficer details--");
    Officer p4("Karim", 45, "Male",11,3);
    int salaray=30000;
    p4.showinfo();
    cout<<"Payment: "<<p4.payment(salaray)<<endl;


    Officer p5;
    p5.showinfo();
    cout<<"Payment: 0"<<endl;



    return 0;
}
*/
public class Main {

public static void main(String[] args) throws IOException {

System.out.println("Person details--");
Person p1 = new Person("Rahul", 25, "Male");
p1.showinfo();

System.out.println();

System.out.println("Student details--");
Student p2 = new Student("Mazid", 35, "Male", 3.87f, "Business");
p2.showStdinfo();

System.out.println();

System.out.println("Teacher details--");
Teacher p3 = new Teacher("Joti", 22, "Female");
p3.set_Salary(25000);
p3.set_employee_id(20145);
p3.set_faculty("CSE");
p3.showinfo();

System.out.println();

System.out.println("Officer details--");
Officer p4 = new Officer("Karim", 45, "Male", 11, 3);
int salaray = 30000;
p4.showinfo();
System.out.println("Payment: " + p4.payment(salaray));

System.out.println();

Officer p5 = new Officer();
p5.showinfo();
System.out.println("Payment: 0");

System.out.println();
}
}
I hope this helps you with your task. 😊

