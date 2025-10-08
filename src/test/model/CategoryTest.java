package model;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CategoryTest {
    private Category category;

    @BeforeEach
    public void setUp(){
        category = new Category("Jordan");
    }

    @Test
    public void testConstructor() {
        assertEquals("Jordan",category.getName());
        assertEquals(0,category.getSize());
    }

    @Test
    public void testInsertSingleShoe(){
        category.insertShoe("Jordan Tatum 4");
        assertEquals(1, category.getSize());
        assertTrue(category.contains("Jordan Tatum 4"));
    }

    @Test
    public void testInsertMultipleShoes(){
        category.insertShoe("Jordan Tatum 4");
        category.insertShoe("Air Jordan 1 Low SE");
        category.insertShoe("Air Jordan 1 Mid");
        assertTrue(category.contains("Jordan Tatum 4"));
        assertTrue(category.contains("Air Jordan 1 Low SE"));
        assertTrue(category.contains("Air Jordan 1 Mid"));
        assertEquals(3,category.getSize());
    }

    @Test
    public void testDuplicateShoes() {
        category.insertShoe("Jordan Tatum 4");
        category.insertShoe("Jordan Tatum 4");
        assertTrue(category.contains("Jordan Tatum 4"));
        assertEquals(1,category.getSize());
    }
}
