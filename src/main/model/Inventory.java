package model;

import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;
import model.Event;
import model.EventLog;


// Main logic class that manages the shoe inventory.
// Allows adding new shoes or increasing the quantity of existing ones, and decreases the stock when a sale occurs.
// can categorize shoes
public class Inventory implements Writable {
    private List<Shoe> shoes;
    private List<Category> categories;

    //EFFECTS : Initializes an empty inventory
    public Inventory() {
        shoes = new ArrayList<>();
        categories = new ArrayList<>();
    }

    //REQUIRES : name and color are non-empty strings and size > 0
    //EFFECTS : returns true that matches name, size, and color
    // if it exists in the inventory. otherwise, return false
    public boolean existCheck(String name,int size, String color) {
        for (Shoe shoe : shoes) {
            if (shoe.getShoeName().equals(name) && shoe.getShoeSize() == size && shoe.getShoeColor().equals(color)) {
                return true;
            }
        }
        return false;
    }

    //REQUIRES : name, color, location are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : adds a new shoe to the inventory if existCheck returns false
    // otherwise, increase stock by calling addStock().
    // create the category if it does not exist.
    public void addShoe(String name, int size, String color, int quantity, String location, String categoryName) {
        if (existCheck(name, size, color)) {
            addStock(name,size,color,quantity);
            EventLog.getInstance().logEvent(new Event("Increase stock of " + name));
        } else {
            Shoe newShoe = new Shoe(name, size, color, quantity, location, false);
            shoes.add(newShoe);
            EventLog.getInstance().logEvent(new Event("Add new Shoes" + name));
        }

        Category category = findCategory(categoryName);
        if (category == null) {
            category = new Category(categoryName);
            addCategory(category);
        }
        category.insertShoe(name);
    }

    //REQUIRES : name and color are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : increases the quantity of the given shoe with given quantity
    // and set isSoldOut to false if it was sold out.
    public void addStock(String name, int size, String color, int quantity) {
        for (Shoe shoe : shoes) {
            if (shoe.getShoeName().equals(name) 
                    && shoe.getShoeSize() == size 
                    && shoe.getShoeColor().equals(color)) {
                shoe.setQuantity(shoe.getShoeQuantity() + quantity);
                EventLog.getInstance().logEvent(new Event("Stock increased : " + name + " : + " + quantity));
                if (shoe.isSoldOut() && shoe.getShoeQuantity() > 0) {
                    shoe.setSoldOut(false);
                }
                break;
            }
        }
    }

    //REQUIRES : name, color and location are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : if quantity reaches 0, marks the shoe as sold out and remove from the list
    // if quantity reaches negative, it throws an exception
    public void removeShoe(String name, int size, String color, String location) {
        Iterator<Shoe> iterator = shoes.iterator();
        while (iterator.hasNext()) {
            Shoe shoe = iterator.next();
            if (shoe.getShoeName().equals(name)
                    && shoe.getShoeSize() == size
                    && shoe.getShoeColor().equals(color)
                    && shoe.getShoeLocation().equals(location)) {
                shoe.markSoldOut();
                iterator.remove();
                EventLog.getInstance().logEvent(new Event("Removed shoe (Sold Out) " + name));
                return;
            }
        }
    }




    //REQUIRES : name and color are non-empty strings and size and quantity > 0
    //MODIFIES : this
    //EFFECTS : removes the quantity of the given shoe with given quantity and if quantity reaches 0, call removeShoe
    public void removeStock(String name, int size, String color, int quantity) {
        boolean found = false;
        for (Shoe shoe : shoes) {
            if (shoe.getShoeName().equals(name)
                    && shoe.getShoeSize() == size
                    && shoe.getShoeColor().equals(color)) {
                found = true;
                int newQuantity = shoe.getShoeQuantity() - quantity;
                EventLog.getInstance().logEvent(new Event("Stock decreased : " + name + " - " + quantity));
                if (newQuantity > 0) {
                    shoe.setQuantity(newQuantity);
                } else if (newQuantity == 0) {
                    removeShoe(name, size, color, shoe.getShoeLocation());
                } else {
                    throw new IllegalArgumentException("Quantity cannot go negative");
                }
                break;
            }
        }
        if (!found) { 
            return;
        }
    }


    //REQUIRES : category is a valid category name
    //MODIFIES : this
    //EFFECTS : remove all shoes that don't match with selected category for searching system
    public void filterByCategory(String categoryName) {
        Category category = findCategory(categoryName);
        if (category == null) {
            return;
        }
        Iterator<Shoe> iterator = shoes.iterator();
        while (iterator.hasNext()) {
            Shoe shoe = iterator.next();
            if (!category.contains(shoe.getShoeName())) {
                iterator.remove();
            }
        }
    }



    //REQUIRES : name is non-empty string
    //EFFECTS : returns list of all shoes that matches with given name
    public List<Shoe> searchByName(String name) {
        List<Shoe> matchedShoes = new ArrayList<>();
        for (Shoe shoe : shoes) {
            if (shoe.getShoeName().equals(name)) {
                matchedShoes.add(shoe);
            }
        }
        return matchedShoes;
    }
    
    //EFFECTS : returns all shoes that in inventory
    public List<Shoe> getAllShoes() {
        return new ArrayList<>(shoes);
    }

    //REQUIRES : name is non-empty string
    //EFFECTS : returns the Category with given name if it exists, otherwise retruns null
    public Category findCategory(String name) {
        for (Category category : categories) {
            if (category.getName().equals(name)) {
                return category;
            }
        }
        return null;
    }

    //REQUIRES : category is not null
    //MODIFIES : this
    //EFFECTS : add the given category to inventory's list if it is not present
    public void addCategory(Category category) {
        boolean exists = false;
        for (Category categoryList : categories) {
            if (categoryList.getName().equals(category.getName())) {
                exists = true;
                break;
            }
        }
        if (!exists) {
            categories.add(category);
            EventLog.getInstance().logEvent(new Event("Category created : " + category.getName()));
        }
    }

    // EFFECTS : returns a list of all category names in the inventory
    public List<String> getAllCategoryNames() {
        List<String> result = new ArrayList<>();
        for (Category category : categories) {
            result.add(category.getName());
        }
        return result;
    }

    // EFFECTS: returns this inventory as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("shoes", shoesToJson());
        json.put("categories", categoriesToJson());
        return json;
    }

    // EFFECTS: returns shoes in this inventory as a JSON array
    private JSONArray shoesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Shoe shoe : shoes) {
            JSONObject shoeJson = new JSONObject();
            shoeJson.put("name", shoe.getShoeName());
            shoeJson.put("size", shoe.getShoeSize());
            shoeJson.put("color", shoe.getShoeColor());
            shoeJson.put("quantity", shoe.getShoeQuantity());
            shoeJson.put("location", shoe.getShoeLocation());
            shoeJson.put("isSoldOut", shoe.isSoldOut());
            for (Category c : categories) {
                if (c.contains(shoe.getShoeName())) {
                    shoeJson.put("category", c.getName());
                    break;
                }
            }
            jsonArray.put(shoeJson);
        }

        return jsonArray;
    }

    // EFFECTS: returns categories in this inventory as a JSON array
    private JSONArray categoriesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Category c : categories) {
            JSONObject categoryJson = new JSONObject();
            categoryJson.put("name", c.getName());
            categoryJson.put("shoes", new JSONArray(c.getShoes()));
            jsonArray.put(categoryJson);
        }

        return jsonArray;
    }

}
