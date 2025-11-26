// Parent class
class Animal {
    public void sound() {
        System.out.println("Animal makes sound");   // Default animal sound
    }
}

// Child class extending parent class
class Dog extends Animal {
    public void sound() {                           // Overriding parent class method
        System.out.println("Dog barks");            // Specific sound for Dog
    }
}

public class InheritanceDemo {                      // Main class for execution
    public static void main(String[] args) {        // Program starts here
        
        Animal obj = new Dog();                     // Upcasting: Animal reference pointing to Dog object
      // Demonstrates runtime polymorphism
        
        obj.sound();                                 // Calls Dog's sound() method (overridden method)
      // Output: "Dog barks"
    }
}
