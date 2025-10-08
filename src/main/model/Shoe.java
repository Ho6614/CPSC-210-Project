package model;

// Data class that represents infromation about a single shoe.
// Includes the attributes : name, size, colour, quantity, location and isSoldOut.
public class Shoe {
    private String name;
    private int size;
    private String color;
    private int quantity;
    private String location;
    private boolean isSoldOut;

    // EFFECTS : shoe has the information of name, size, color, quantity and location
    // REQUIRES : name, color, location are non-empty strings, size and quantity > 0 and isSoldOut is false when quantity > 0
    public Shoe(String name, int size, String color, int quantity, String location, boolean isSoldOut){
        // stub
    }

    public void setQuantity(int quantity){
        // stub
    }

    public void setSoldOut(boolean soldOut){
        // stub
    }

    public String getShoeName(){
        return null;
    }

    public int getShoeSize(){
        return 0;
    }

    public String getShoeColor(){
        return null;
    }

    public int getShoeQuantity(){
        return 0;
    }

    public String getShoeLocation(){
        return null;
    }

    public boolean isSoldOut(){
        return false;
    }
    
    // MODIFIES : this
    // EFFECTS : marks shoe as sold out and set its quantity to 0
    public void markSoldOut(){
        // stub
    }
}
