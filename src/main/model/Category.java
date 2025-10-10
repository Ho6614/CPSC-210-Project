package model;
import java.util.List;
// Categoring container for the given shoes. The actual shoe is in inventory 
// and category will refer to that shoe
public class Category {
    private String name;
    private List<String> shoes;

    public Category(String name){
        // stub
    }
    
    //REQUIRES : shoe is a non-empty string
    //MODIFIES : this
    //EFFECTS : adds the shoe with given name into category 
    // if it is not already present
    public void insertShoe(String name){
        //stub
    }

    //EFFECTS : returns true if name is in category
    public boolean contains(String name){
        return false;
    }

    //EFFECTS : returns the name of category
    public String getName(){
        return null;
    }
    //EFFECTS : return the size of the category
    public int getSize() {
        return 0;
    }
    //EFFECTS : returns a list of all shoe names in this category
    public List<String> getShoes(){
        return null;
    }
}
