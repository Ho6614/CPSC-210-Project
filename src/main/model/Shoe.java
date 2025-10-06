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
    public Shoe(String name, int size, String color, int quantity, String location, boolean isSoldOut){
        this.name = name;
        this.size = size;
        this.color = color;
        this.quantity = quantity;
        this.location = location;
        this.isSoldOut = isSoldOut;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public void setSoldOut(boolean soldOut){
        this.isSoldOut = soldOut;
    }

    public String getShoeName(){
        return this.name;
    }
    public int getShoeSize(){
        return this.size;
    }
    public String getShoeColor(){
        return this.color;
    }
    public int getShoeQuantity(){
        return this.quantity;
    }
    public String getShoeLoaction(){
        return this.location;
    }
    public boolean isSoldOut(){
        return isSoldOut;
    }
    
    public void markSoldOut(){
        this.isSoldOut = true;
        this.quantity = 0;
    }
}
