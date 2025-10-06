package model;
import java.util.List;
import java.util.ArrayList;
import model.Shoe;

// Main logic class that manages the shoe inventory.
// Allows adding new shoes or increasing the quantity of existing ones, and decreases the stock when a sale occurs.
// Shoes can be filtered by category and searched by location
public class Inventory {
    private List<Shoe> shoes;

    //EFFECTS : Initializes an empty inventory
    public Inventory(){
        shoes = new ArrayList<>();
    }
    //EFFECTS : returns true that matches name, size, and color
    // if it exists in the inventory
    // otherwise, return false
    public boolean existCheck(String name,int size, String color){
        for (Shoe shoe : shoes) {
            if(shoe.getShoeName().equals(name)&&shoe.getShoeSize()==size&&shoe.getShoeColor().equals(color)){
                return true;
            }
        }
        return false;
    }
    //MODIFIES : this
    //EFFECTS : adds a new shoe to the inventory if existCheck returns false
    // otherwise, increase stock by calling addStock().
    public void addShoe(String name, int size, String color, int quantity, String location){
        boolean exist = existCheck(name, size, color);
        if(exist){
            addStock(name,size,color, quantity);
        }else{
            shoes.add(new Shoe(name,size,color,quantity,location,false));
        }
    }

    //MODIFIES : this
    //EFFECTS : increases the quantity of the given shoe with given quantity
    // and set isSoldOut to false if it was sold out.
    public void addStock(String name, int size, String color, int quantity){
        for (Shoe shoe : shoes) {
            shoe.setQuantity(shoe.getShoeQuantity()+quantity);
            if(shoe.isSoldOut() && shoe.getShoeQuantity() > 0){
                shoe.setSoldOut(false);
            }
        }
    }
    //MODIFIES : this
    //EFFECTS : removes the shoe from the list if it is sold out.
    public void removeShoe(String name, int size, String color, int quantity, String location){
        for (Shoe shoe : shoes) {
            if(shoe.getShoeQuantity()-quantity>0){
                removeStock(name, size, color, quantity);
            } else if (shoe.getShoeQuantity()-quantity == 0) {
                shoe.setSoldOut(true);
            } else {
                //stub Exception for negative stocks
            }
        }
    }
    //MODIFIES : this
    //EFFECTS : removes the quantity of the given shoe with given quantity
    // and set isSoldOut to true if it is sold out.
    public void removeStock(String name,int size, String color, int quantity){
        for (Shoe shoe : shoes) {
            shoe.setQuantity(shoe.getShoeQuantity()-quantity);
        }
    }
}
