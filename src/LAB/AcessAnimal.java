package LAB;

abstract class Animal {
    // Field for the name of the animal
    private String name;
 
    // Constructor to set the name of the animal
    public Animal(String name) {
        this.name = name;
    }
 
    // Abstract method makeSound
    public abstract void makeSound();
 
    // Concrete method to get the name of the animal
    public String getName() {
        return name;
    }
     
    public void eat() {
        System.out.println(getName()+" is eating food");
    }
}
 
class Dog extends Animal {
    public Dog(String name) {
        super(name); // Call the constructor of the Animal class
    }
 
    // Implementing the abstract method for Dog
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Bark");
    }
}
 
class Cat extends Animal {
    public Cat(String name) {
        super(name); // Call the constructor of the Animal class
    }
 
    // Implementing the abstract method for Cat
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow");
    }
}
 
public class AcessAnimal {
 
    public static void main(String[] args) {
        Animal dog = new Dog("Buddy");
        dog.makeSound(); // Output: Buddy says: Bark
        dog.eat(); //Output: Buddy is eating food
 
        Animal cat = new Cat("Whiskers");
        cat.makeSound(); // Output: Whiskers says: Meow
        cat.eat(); //Output: Buddy is eating food
    }
}