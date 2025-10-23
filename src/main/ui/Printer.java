package ui;

import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Shoe;

@ExcludeFromJacocoGeneratedReport

// Handles all console printing for ShoeApp
public class Printer {


    // EFFECTS: prints general message
    public void printMessage(String message) {
        System.out.println(message);
    }

    // EFFECTS: prints welcome message
    public void printWelcome() {
        System.out.println(" Welcome to the Shoe Inventory App! ");
    }

    // EFFECTS: prints list of shoes
    public void printShoes(List<Shoe> shoes) {
        System.out.println("\n--- Shoe List ---");
        for (Shoe shoe : shoes) {
            System.out.println("Name: " + shoe.getShoeName()
                    + " | Size: " + shoe.getShoeSize()
                    + " | Color: " + shoe.getShoeColor()
                    + " | Quantity: " + shoe.getShoeQuantity()
                    + " | Location: " + shoe.getShoeLocation()
                    + " | SoldOut: " + shoe.isSoldOut());
        }
    }

    // EFFECTS: prints list of category names
    public void printCategories(List<String> categories) {
        System.out.println("\n--- Category List ---");
        for (String name : categories) {
            System.out.println("- " + name);
        }
    }
}
