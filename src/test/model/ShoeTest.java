package model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;
@ExcludeFromJacocoGeneratedReport
public class ShoeTest {
    private Shoe shoe;



    @BeforeEach
    public void setUp() {
        shoe = new Shoe("Jordan",270,"Black",3,"Aisle 3",false);
    }

    @Test
    public void testConstructor(){
        assertEquals("Jordan",shoe.getShoeName());
        assertEquals(270,shoe.getShoeSize());
        assertEquals("Black",shoe.getShoeColor());
        assertEquals(3,shoe.getShoeQuantity());
        assertEquals("Aisle 3",shoe.getShoeLocation());
        assertFalse(shoe.isSoldOut());
    }

    @Test
    public void testGetStatusDescription_SoldOut() {
        shoe.markSoldOut();
        assertEquals("Jordan is sold out.", shoe.getStatusDescription());
    }

    @Test
    public void testMarkSoldOut(){
        shoe.markSoldOut();
        assertEquals(0,shoe.getShoeQuantity());
        assertTrue(shoe.isSoldOut());
    }
    @Test
    public void testGetStatusDescription_Available() {
        shoe.setQuantity(10);
        shoe.setSoldOut(false);
        assertEquals("Jordan is available (10 in stock).", shoe.getStatusDescription());
}
    @Test
    public void testGetStatusDescription_RunningLow() {
        shoe.setQuantity(3);   // 3 < 5 → running low
        shoe.setSoldOut(false);
        assertEquals("Jordan is running low (3 left).", shoe.getStatusDescription());
}
    @Test
    public void testGetStatusDescription_ZeroQuantityNotSoldOut() {
    
        shoe.setQuantity(0);    
        shoe.setSoldOut(false);
        assertEquals("Jordan is sold out.", shoe.getStatusDescription());
}

}
