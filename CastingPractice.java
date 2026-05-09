package com.jsp.Mod2.Casting;

/**
 * Topic: Upcasting and Downcasting
 * Real-World Example: Coffee Ordering System
 */
class Coffee {
    void drink() {
        System.out.println("Drinking generic coffee...");
    }
}

class Cappuccino extends Coffee {
    @Override
    void drink() {
        System.out.println("Drinking a frothy Cappuccino.");
    }

    // Specific method only in Child class
    void addMilkFoam() {
        System.out.println("Adding extra milk foam to the Cappuccino...");
    }
}

public class CastingPractice {
    public static void main(String[] args) {
        
        // 1. UPCASTING (Implicitly done by Compiler)
        // Parent reference = Child Object
        Coffee myDrink = new Cappuccino(); 
        myDrink.drink(); // Calls the Overridden version
        
        // myDrink.addMilkFoam(); // ERROR: Parent reference cannot see Child-specific methods
        
        System.out.println("------------------------------------");

        // 2. DOWNCASTING (Explicitly done by Programmer)
        // Check if the object is actually a Cappuccino before downcasting
        if (myDrink instanceof Cappuccino) {
            Cappuccino myCap = (Cappuccino) myDrink; // Explicit Cast
            myCap.addMilkFoam(); // Now we can access the specific method!
        }
    }
}