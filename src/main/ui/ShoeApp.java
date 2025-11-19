package ui;

import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Inventory;
import model.Shoe;
import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.IOException;

@ExcludeFromJacocoGeneratedReport
// User interface for Shoe Inventory application.
// Handles user input and interacts with Inventory and user.
public class ShoeApp {
    
    private Inventory inventory;
    private Printer printer;
    private Scanner input;

    private static final String JSON_STORE = "./data/inventory.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: initializes Inventory, Printer, Scanner, JSON tools, and runs main menu loop
    public ShoeApp() {
        inventory = new Inventory();
        printer = new Printer();
        input = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runApp();
    }

    // EFFECTS: runs the main menu loop until user chooses to quit
    private void runApp() {
        boolean running = true;
        printer.printWelcome();
        askLoadInventory();
        while (running) {
            displayMenu();
            String command = input.nextLine();
            if (command.equalsIgnoreCase("Q")) {
                handleQuit();
                running = false;
            } else {
                handleCommand(command);
            }
        }
        printer.printMessage("Goodbye!");
    }
    // EFFECTS: prompts the user whether to load existing inventory daa
    //          if user enters "Y", loads inventory from file
    //          otherwise starts with an empty inventory (does nothing).

    private void askLoadInventory() {
        printer.printMessage("Load existing data? (Y/N): ");
        String choice = input.nextLine().trim().toUpperCase();

        if (choice.equals("Y")) {
            loadInventory();
        } else {
            printer.printMessage("Starting with an empty inventory.");
        }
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

    // EFFECTS: loads inventory data from file if available
    private void loadInventory() {
        try {
            inventory = jsonReader.read();
            printer.printMessage("Loaded inventory data from " + JSON_STORE);
        } catch (IOException e) {
            printer.printMessage("No existing data found. Starting with an empty inventory.");
        }
    }

    // EFFECTS: saves current inventory data to file
    private void saveInventory() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory);
            jsonWriter.close();
            printer.printMessage("Saved inventory data to " + JSON_STORE);
        } catch (IOException e) {
            printer.printMessage("Error saving to file: " + JSON_STORE);
        }
    }

    // EFFECTS: asks user if they want to save before quitting
    private void handleQuit() {
        printer.printMessage("Would you like to save your current data? (Y/N): ");
        String choice = input.nextLine().trim().toUpperCase();
        if (choice.equals("Y")) {
            saveInventory();
        } else {
            printer.printMessage("Changes were not saved.");
        }
    }
}
