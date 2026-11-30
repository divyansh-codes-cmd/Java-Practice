/*
 * Inheritance in Java is an OOP concept where a child class acquires the fields and methods of a parent class.
 * It uses the 'extends' keyword to establish an "IS-A" relationship between classes.
 * This promotes code reusability and allows method overriding for runtime polymorphism.
 */


/*
 * ============================================================================
 * ALL 5 TYPES OF INHERITANCE IN JAVA (COMBINED IN ONE PROGRAM)
 * ============================================================================
 * 1. Single Inheritance:       Dog extends Animal
 * 2. Multilevel Inheritance:   Puppy extends Dog (which extends Animal)
 * 3. Hierarchical Inheritance: Dog extends Animal AND Cat extends Animal
 * 4. Multiple Inheritance:     GuideDog implements Trainable, Friendly
 * 5. Hybrid Inheritance:       GuideDog extends Dog AND implements interfaces
 *                              (Combines Hierarchical/Single + Multiple)
 * ============================================================================
 */

// Base Superclass (Parent)
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}

// 1. SINGLE INHERITANCE (Dog -> Animal)
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}

// 2. MULTILEVEL INHERITANCE (Puppy -> Dog -> Animal)
class Puppy extends Dog {
    void weep() {
        System.out.println("The puppy weeps.");
    }
}

// 3. HIERARCHICAL INHERITANCE (Cat -> Animal, alongside Dog -> Animal)
class Cat extends Animal {
    void meow() {
        System.out.println("The cat meows.");
    }
}

// Interfaces for Multiple & Hybrid Inheritance
interface Trainable {
    void guide();
}

interface Friendly {
    void greet();
}

// 4. MULTIPLE INHERITANCE (implements Trainable, Friendly)
// 5. HYBRID INHERITANCE (extends Dog + implements Trainable, Friendly)
class GuideDog extends Dog implements Trainable, Friendly {
    @Override
    public void guide() {
        System.out.println("GuideDog helps its owner cross the street.");
    }

    @Override
    public void greet() {
        System.out.println("GuideDog wags its tail happily.");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        System.out.println("=== 1. Single Inheritance (Dog) ===");
        Dog dog = new Dog();
        dog.eat();  // From Animal
        dog.bark(); // From Dog

        System.out.println("\n=== 2. Multilevel Inheritance (Puppy) ===");
        Puppy puppy = new Puppy();
        puppy.eat();  // From Animal
        puppy.bark(); // From Dog
        puppy.weep(); // From Puppy

        System.out.println("\n=== 3. Hierarchical Inheritance (Cat) ===");
        Cat cat = new Cat();
        cat.eat();  // From Animal
        cat.meow(); // From Cat

        System.out.println("\n=== 4 & 5. Multiple & Hybrid Inheritance (GuideDog) ===");
        GuideDog guideDog = new GuideDog();
        guideDog.eat();   // From Animal (via Dog)
        guideDog.bark();  // From Dog
        guideDog.guide(); // From Trainable interface
        guideDog.greet(); // From Friendly interface
    }
}

////////////////----------- OUTPUT --------------/////////////////

// === 1. Single Inheritance (Dog) ===
// This animal eats food.
// The dog barks.

// === 2. Multilevel Inheritance (Puppy) ===
// This animal eats food.
// The dog barks.
// The puppy weeps.

// === 3. Hierarchical Inheritance (Cat) ===
// This animal eats food.
// The cat meows.

// === 4 & 5. Multiple & Hybrid Inheritance (GuideDog) ===
// This animal eats food.
// The dog barks.
// GuideDog helps its owner cross the street.
// GuideDog wags its tail happily.