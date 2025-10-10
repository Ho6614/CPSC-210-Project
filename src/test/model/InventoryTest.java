package model;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {
    private Inventory inventory;

    @BeforeEach
    public void setUp() {
        inventory = new Inventory();
    }

    @Test
    public void testConstructor() {
        assertEquals(0, inventory.getAllShoes().size());
    }

    @Test
    public void testAddShoe() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        List<Shoe> shoes = inventory.getAllShoes();

        assertEquals(1, shoes.size());
        assertEquals("Jordan 1", shoes.get(0).getShoeName());
        assertEquals(270, shoes.get(0).getShoeSize());
        assertEquals("Black", shoes.get(0).getShoeColor());
        assertEquals(3, shoes.get(0).getShoeQuantity());
        assertEquals("Aisle 3", shoes.get(0).getShoeLocation());
        assertFalse(shoes.get(0).isSoldOut());
    }

    @Test
    public void testAddStock() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.addShoe("Jordan 1", 270, "Black", 1, "Aisle 3", "Jordan");

        List<Shoe> shoes = inventory.getAllShoes();
        assertEquals(4, shoes.get(0).getShoeQuantity());
    }

    @Test
    public void testRemoveShoe() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeShoe("Jordan 1", 270, "Black", 3, "Aisle 3");

        List<Shoe> shoes = inventory.getAllShoes();
        assertTrue(shoes.isEmpty());
    }

    @Test
    public void testRemoveStock() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 1", 270, "Black", 1);

        List<Shoe> shoes = inventory.getAllShoes();
        assertEquals(2, shoes.get(0).getShoeQuantity());
    }

    @Test
    public void testExistCheck() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        assertTrue(inventory.existCheck("Jordan 1", 270, "Black"));

        inventory.removeShoe("Jordan 1", 270, "Black", 3, "Aisle 3");
        assertFalse(inventory.existCheck("Jordan 1", 270, "Black"));
    }

    @Test
    public void testFilterByCategory() {
        Category jordan = new Category("Jordan");
        inventory.addCategory(jordan);

        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.addShoe("Luka .77", 270, "White", 2, "Aisle 2", "Jordan");
        inventory.addShoe("Air Force 1", 270, "White", 5, "Aisle 5", "Nike");

        inventory.filterByCategory("Jordan");

        List<Shoe> filtered = inventory.getAllShoes();
        assertEquals(2, filtered.size());
        for (Shoe shoe : filtered) {
            assertTrue(jordan.contains(shoe.getShoeName()));
        }
    }
}
