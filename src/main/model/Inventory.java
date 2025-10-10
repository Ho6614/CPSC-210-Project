package model;
import java.util.List;
import java.util.ArrayList;
import model.Shoe;

// Main logic class that manages the shoe inventory.
// Allows adding new shoes or increasing the quantity of existing ones, and decreases the stock when a sale occurs.
// can categorize shoes
public class Inventory {
    private List<Shoe> shoes;
    private List<Category> categories;

    //EFFECTS : Initializes an empty inventory
    public Inventory(){
        // stub
    }

    //REQUIRES : name and color are non-empty strings and size > 0
    //EFFECTS : returns true that matches name, size, and color
    // if it exists in the inventory. otherwise, return false
    public boolean existCheck(String name,int size, String color){
        return false;
    }

    //REQUIRES : name, color, location are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : adds a new shoe to the inventory if existCheck returns false
    // otherwise, increase stock by calling addStock().
    // create the category if it does not exist.
    public void addShoe(String name, int size, String color, int quantity, String location, String categoryName){
        // stub
    }

    //REQUIRES : name and color are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : increases the quantity of the given shoe with given quantity
    // and set isSoldOut to false if it was sold out.
    public void addStock(String name, int size, String color, int quantity){
        // stub
    }

    //REQUIRES : name, color and location are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : if quantity reaches 0, marks the shoe as sold out and remove from the list
    // if quantity reaches negative, it throws an exception
    public void removeShoe(String name, int size, String color, int quantity, String location){
        // stub
    }

    //REQUIRES : name and color are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : removes the quantity of the given shoe with given quantity and if quantity reaches 0, call removeShoe
    public void removeStock(String name,int size, String color, int quantity){
        // stub
    }

    //REQUIRES : category is a valid category name
    //MODIFIES : this
    //EFFECTS : remove all shoes that don't match with selected category for searching system
    public void filterByCategory(String category){
        // stub
    }

    //REQUIRES : name is non-empty string
    //EFFECTS : returns list of all shoes that matches with given name
    public List<Shoe> searchByName(String name){
        return null;
    }
    
    //EFFECTS : returns all shoes that in inventory
    public List<Shoe> getAllShoes(){
        return null;
    }

    //REQUIRES : name is non-empty string
    //EFFECTS : returns the Category with given name if it exists, otherwise retruns null
    public Category findCategory(String name){
        return null;
    }

    //REQUIRES : category is not null
    //MODIFIES : this
    //EFFECTS : add the given category to inventory's list if it is not present
    public void addCategory(Category category){
        //stub
    }

    // EFFECTS : returns a list of all category names in the inventory
    public List<String> getAllCategoryNames(){
        return null;
    }
}
