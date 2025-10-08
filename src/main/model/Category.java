package model;
import java.util.List;

public class Category {
    private String name;
    private List<String> shoes;

    public Category(String name){
        // stub
    }
    
    //REQUIRES : shoe is a non-empty string
    //MODIFIES : this
    //EFFECTS : adds the shoe with given name into category 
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
    
    public int getSize() {
        return 0;
    }
}
