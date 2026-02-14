package abc;
//final class (cannot be inherited)
final class Vehicle {
	static void showType() {
     System.out.println("This is a vehicle");
 }
}

class Parent {
 // final variable (constant)
 final int speed = 100;
 
 // final method (cannot be overridden)
 final void displaySpeed() {
     System.out.println("Speed is: " + speed);
 }
}

class Child extends Parent {
 // If you try to override displaySpeed(), it will give error
 // because it is final in Parent class
	
 void show() {
     System.out.println("Child class method");
 }
}

public class FinalDemo {
 public static void main(String[] args) {
     // final variable demo
     Parent p = new Parent();
     p.displaySpeed();

     // Un commenting below line will cause error
     // p.speed = 200;   // ❌ Not allowed

     // final method demo
     Child c = new Child();
     c.displaySpeed();  // inherited but not overridden

     // final class demo
     Vehicle v = new Vehicle();
     v.showType();

     // You cannot extend Vehicle because it is final
 }
}
