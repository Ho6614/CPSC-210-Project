package model;

import java.util.ArrayList;
import java.util.List;

// Categoring container for the given shoes. The actual shoe is in inventory 
// and category will refer to that shoe
public class Category {
    private String name;
    private List<String> shoes; 

    //EFFECTS : Initialize the Category with given name and empty shoes List
    public Category(String name) {
        this.name = name;
        shoes = new ArrayList<>();
    }
    
    //REQUIRES : shoe is a non-empty string
    //MODIFIES : this
    //EFFECTS : adds the shoe with given name into category 
    // if it is not already present
    public void insertShoe(String name) {
        if (name != null && !name.isEmpty() && !shoes.contains(name)) {
            shoes.add(name);
        }
    } 

    //EFFECTS : returns true if name is in category
    public boolean contains(String name) {
        return shoes.contains(name);
    }

    //EFFECTS : returns the name of category
    public String getName() {
        return name;
    }

    //EFFECTS : return the size of the category
    public int getSize() {
        return shoes.size();
    }

    //EFFECTS : returns a list of all shoe names in this category
    public List<String> getShoes() {
        return new ArrayList<String>(shoes);
    }
}
