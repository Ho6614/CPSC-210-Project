package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;
@ExcludeFromJacocoGeneratedReport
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
    public void testAddStockSoldOutShoe(){
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        Shoe shoe = inventory.getAllShoes().get(0);
        shoe.markSoldOut();
        assertTrue(shoe.isSoldOut());
        inventory.addStock("Jordan 1",270,"Black",3);
        assertFalse(shoe.isSoldOut());
        assertEquals(3,shoe.getShoeQuantity());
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
        inventory.removeShoe("Jordan 1", 270, "Black", "Aisle 3");

        List<Shoe> shoes = inventory.getAllShoes();
        assertTrue(shoes.isEmpty());
    }

    @Test
    public void testRemoveStockEmpty(){
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 1", 270, "Black", 3);
        assertTrue(inventory.getAllShoes().isEmpty());
    }

    @Test
    public void testRemoveShoeNotFound() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 2", 270, "Black", 3);
        assertEquals(1,inventory.getAllShoes().size());
    }

    @Test
    public void testRemoveStock() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 1", 270, "Black", 1);

        List<Shoe> shoes = inventory.getAllShoes();
        assertEquals(2, shoes.get(0).getShoeQuantity());
    }

    @Test
    public void testRemoveStockNoMatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 2", 270, "Black", 3);
        assertEquals(1,inventory.getAllShoes().size());
    }
    @Test
    public void testExistCheck() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        assertTrue(inventory.existCheck("Jordan 1", 270, "Black"));

        inventory.removeShoe("Jordan 1", 270, "Black", "Aisle 3");
        assertFalse(inventory.existCheck("Jordan 1", 270, "Black"));
    }
    @Test
    public void testFilterByCategoryEmptyListDoesNothing() {
        inventory.filterByCategory("Jordan");
        assertTrue(inventory.getAllShoes().isEmpty());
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

    @Test
    public void testFilterByCategoryNullCategory(){
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.filterByCategory("null");
        assertEquals(1, inventory.getAllCategoryNames().size());
    }

    @Test
    public void testAddCategoryAlreadyExist() {
        Category jordan = new Category("Jordan");
        inventory.addCategory(jordan);
        inventory.addCategory(jordan);

        List<String> names = inventory.getAllCategoryNames();
        assertEquals(1,names.size());
    }

    @Test
    public void testSearchByNameNoResult(){
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        List<Shoe> result = inventory.searchByName("Adidas");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testFindCategoryReturnsNullWhenNotFound() {
        assertNull(inventory.findCategory("Nonexistent"));
    }

    @Test
    public void testAddCategoryWhenNotExist() {
        Category newCat = new Category("Retro");
        inventory.addCategory(newCat);
        assertEquals(1, inventory.getAllCategoryNames().size());
        assertTrue(inventory.getAllCategoryNames().contains("Retro"));
    }

    @Test
    public void testAddShoeCreatesCategoryIfNotExist() {
        assertTrue(inventory.getAllCategoryNames().isEmpty());
        inventory.addShoe("New Balance 550", 260, "White", 2, "Aisle 6", "NewBalance");
        assertTrue(inventory.getAllCategoryNames().contains("NewBalance"));
    }

    @Test
    public void testSearchByNameMultipleResults() {
        inventory.addShoe("Jordan 1", 270, "Black", 2, "Aisle 1", "Jordan");
        inventory.addShoe("Jordan 1", 275, "White", 1, "Aisle 2", "Jordan");
        List<Shoe> result = inventory.searchByName("Jordan 1");
        assertEquals(2, result.size());
    }

    @Test
    public void testAddStockNoMatchDoesNothing() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        inventory.addStock("Nike Air", 270, "White", 2);
        List<Shoe> shoes = inventory.getAllShoes();
        assertEquals(1, shoes.size());
        assertEquals(3, shoes.get(0).getShoeQuantity());
    }

    @Test
    public void testRemoveShoeNoMatchDoesNothing() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeShoe("Jordan 2", 270, "Black", "Aisle 3");
        assertEquals(1, inventory.getAllShoes().size());
    }

    @Test
    public void testFindCategoryReturnsExistingCategory() {
        Category c = new Category("Jordan");
        inventory.addCategory(c);
        Category found = inventory.findCategory("Jordan");
        assertNotNull(found);
        assertEquals("Jordan", found.getName());
    }

    @Test
    public void testFilterByCategoryWhenNoShoes() {
        inventory.addCategory(new Category("Jordan"));
        inventory.filterByCategory("Jordan");
        assertTrue(inventory.getAllShoes().isEmpty());
    }

    @Test
    public void testAddShoeToExistingCategory() {
        Category jordan = new Category("Jordan");
        inventory.addCategory(jordan);
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        assertEquals(1, inventory.getAllShoes().size());
        assertTrue(jordan.contains("Jordan 1"));
}

    @Test
    public void testAddCategoryMultipleDifferentOnes() {
        inventory.addCategory(new Category("Jordan"));
        inventory.addCategory(new Category("Nike"));
        List<String> names = inventory.getAllCategoryNames();
        assertEquals(2, names.size());
        assertTrue(names.contains("Jordan"));
        assertTrue(names.contains("Nike"));
}

    @Test
    public void testRemoveStockNoShoesAtAll() {
        inventory.removeStock("Jordan 1", 270, "Black", 1);
        assertTrue(inventory.getAllShoes().isEmpty());
}
    @Test
    public void testExistCheckSizeMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        assertFalse(inventory.existCheck("Jordan 1", 275, "Black"));
}

    @Test
    public void testExistCheckColorMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        assertFalse(inventory.existCheck("Jordan 1", 270, "Red"));
}

    @Test
    public void testAddStockSizeMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        inventory.addStock("Jordan 1", 275, "Black", 5);
        assertEquals(3, inventory.getAllShoes().get(0).getShoeQuantity());
}
    @Test
    public void testAddStockColorMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        inventory.addStock("Jordan 1", 270, "Red", 5);
        assertEquals(3, inventory.getAllShoes().get(0).getShoeQuantity());
}
    @Test
    public void testAddStockNotSoldOut() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 1", "Jordan");
        inventory.addStock("Jordan 1", 270, "Black", 5);
        Shoe shoe = inventory.getAllShoes().get(0);
        assertFalse(shoe.isSoldOut());
        assertEquals(8, shoe.getShoeQuantity());
}
    @Test
    public void testAddStockSoldOutZeroQuantity() {
        inventory.addShoe("Jordan 1", 270, "Black", 0, "Aisle 1", "Jordan");
        Shoe shoe = inventory.getAllShoes().get(0);
        shoe.markSoldOut();
        inventory.addStock("Jordan 1", 270, "Black", 0);
        assertTrue(shoe.isSoldOut());
        assertEquals(0, shoe.getShoeQuantity());
}
    @Test
        public void testRemoveShoeSizeMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeShoe("Jordan 1", 275, "Black", "Aisle 3");
        assertEquals(1, inventory.getAllShoes().size());
}
    @Test
    public void testRemoveShoeColorMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeShoe("Jordan 1", 270, "Red", "Aisle 3");
        assertEquals(1, inventory.getAllShoes().size());
}

    @Test
    public void testRemoveShoeLocationMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeShoe("Jordan 1", 270, "Black", "Aisle X");
        assertEquals(1, inventory.getAllShoes().size());
}
    @Test
    public void testRemoveStockNegativeQuantityThrowsException() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        try {
            inventory.removeStock("Jordan 1", 270, "Black", 5);
            fail("Expected IllegalArgumentException was not thrown");
        } catch (IllegalArgumentException e) {
            //expected
        }
}
    @Test
    public void testRemoveStockSizeMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");
        inventory.removeStock("Jordan 1", 275, "Black", 1);
        assertEquals(1, inventory.getAllShoes().size());
        assertEquals(3, inventory.getAllShoes().get(0).getShoeQuantity());
}
    @Test
    public void testRemoveStockColorMismatch() {
        inventory.addShoe("Jordan 1", 270, "Black", 3, "Aisle 3", "Jordan");

        inventory.removeStock("Jordan 1", 270, "Red", 1);
        assertEquals(1, inventory.getAllShoes().size());
        assertEquals(3, inventory.getAllShoes().get(0).getShoeQuantity());
}

}
