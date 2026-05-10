public class Animal {

  // field and method of the parent class
  protected String name;
  public void eat() {
    System.out.println("I can eat");
  }
}

// inherit from Animal
public class Dog extends Animal {

  // new method in subclass
  super(name);
  public void display() {
    System.out.println("My name is " + name);
  }
}
