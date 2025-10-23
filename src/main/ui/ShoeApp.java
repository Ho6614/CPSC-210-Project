package ui;

import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Inventory;
import model.Shoe;


@ExcludeFromJacocoGeneratedReport

// User interface for Shoe Inventory application.
// Handles user input and interacts with Inventory and user.
public class ShoeApp {
    
    private Inventory inventory;
    private Printer printer;
    private Scanner input;

    // EFFECTS: initializes Inventory, Printer, Scanner, and runs main menu loop
    public ShoeApp() {
        inventory = new Inventory();
        printer = new Printer();
        input = new Scanner(System.in);
        runApp();
    }

    // EFFECTS: runs the main menu loop until user chooses to quit
    private void runApp() {
        boolean running = true;
        printer.printWelcome();
        while (running) {
            displayMenu();
            String command = input.nextLine();
            if (command.equals("Q")) {
                running = false;
            } else {
                handleCommand(command);
            }
        }
        printer.printMessage("Goodbye!");
    }

    // EFFECTS: displays the main menu options
    public void displayMenu() {
        System.out.print("\n");
        printer.printMessage("==== Shoe Inventory Menu ====");
        printer.printMessage("1. Add new shoe");
        printer.printMessage("2. Remove stock");
        printer.printMessage("3. Search by name");
        printer.printMessage("4. Filter by category");
        printer.printMessage("5. View all shoes");
        printer.printMessage("6. View all categories");
        printer.printMessage("Q. Quit");
        printer.printMessage("Select an option: ");
    }

    // REQUIRES: command is non-empty string
    // EFFECTS: handles user command input and calls corresponding Inventory methods
    public void handleCommand(String command) {
        switch (command) {
            case "1":
                handleAddShoe();
                break;
            case "2":
                handleRemoveStock();
                break;
            case "3":
                handleSearchByName();
                break;
            case "4":
                handleFilterByCategory();
                break;
            case "5":
                handleViewAllShoes();
                break;
            case "6":
                handleViewAllCategories();
                break;
            default:
                printer.printMessage("Invalid command. Please try again.");
        }
    }

    // EFFECTS: prompts user for shoe info and adds it to inventory
    private void handleAddShoe() {
        printer.printMessage("Enter shoe name: ");
        String name = input.nextLine();

        printer.printMessage("Enter size (integer): ");
        int size = Integer.parseInt(input.nextLine());

        printer.printMessage("Enter color: ");
        String color = input.nextLine();

        printer.printMessage("Enter quantity: ");
        int quantity = Integer.parseInt(input.nextLine());

        printer.printMessage("Enter location: ");
        String location = input.nextLine();

        printer.printMessage("Enter category name: ");
        String category = input.nextLine();

        inventory.addShoe(name, size, color, quantity, location, category);
        printer.printMessage("Shoe added or updated");
    }

    // EFFECTS: prompts user for shoe info and decreases stock
    private void handleRemoveStock() {
        printer.printMessage("Enter shoe name: ");
        String name = input.nextLine();

        printer.printMessage("Enter size: ");
        int size = Integer.parseInt(input.nextLine());

        printer.printMessage("Enter color: ");
        String color = input.nextLine();

        printer.printMessage("Enter quantity to remove: ");
        int quantity = Integer.parseInt(input.nextLine());

        inventory.removeStock(name, size, color, quantity);
        printer.printMessage("Stock updated");
    }

    // EFFECTS: searches shoes by name and prints results
    private void handleSearchByName() {
        printer.printMessage("Enter shoe name to search: ");
        String name = input.nextLine();
        List<Shoe> result = inventory.searchByName(name);
        if (result.isEmpty()) {
            printer.printMessage("No shoes found with that name.");
        } else {
            printer.printShoes(result);
        }
    }

    // EFFECTS: filters and shows shoes belonging to a category
    private void handleFilterByCategory() {
        printer.printMessage("Enter category name: ");
        String categoryName = input.nextLine();
        inventory.filterByCategory(categoryName);
        List<Shoe> filtered = inventory.getAllShoes();
        if (filtered.isEmpty()) {
            printer.printMessage("No shoes found for this category.");
        } else {
            printer.printShoes(filtered);
        }
    }

    // EFFECTS: displays all shoes in inventory
    private void handleViewAllShoes() {
        List<Shoe> allShoes = inventory.getAllShoes();
        if (allShoes.isEmpty()) {
            printer.printMessage("No shoes in inventory.");
        } else {
            printer.printShoes(allShoes);
        }
    }

    // EFFECTS: displays all category names
    private void handleViewAllCategories() {
        List<String> categories = inventory.getAllCategoryNames();
        if (categories.isEmpty()) {
            printer.printMessage("No categories available.");
        } else {
            printer.printCategories(categories);
        }
    }
}
