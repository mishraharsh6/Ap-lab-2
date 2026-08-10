// Main.java

public class Main {

    public static void main(String[] args) {

        // Object creation
        Child child = new Child("Rahul");

        // Calling inherited method
        child.cook();

        // Method overriding
        child.work();

        // Method overloading
        child.play();
        child.play("Cricket");

        // Encapsulation
        System.out.println("Child Name: " + child.getName());
    }
}