// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import model.Inventory;
import model.Shoe;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport

class JsonReaderTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Inventory inv = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyInventory() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyInventory.json");
        try {
            Inventory inv = reader.read();
            assertEquals(0, inv.getAllShoes().size());
            assertEquals(0, inv.getAllCategoryNames().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralInventory() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralInventory.json");
        try {
            Inventory inv = reader.read();

            List<Shoe> shoes = inv.getAllShoes();
            assertEquals(2, shoes.size());

            Shoe s1 = shoes.get(0);
            assertEquals("AirMax", s1.getShoeName());
            assertEquals(42, s1.getShoeSize());
            assertEquals("Black", s1.getShoeColor());
            assertFalse(s1.isSoldOut());

            Shoe s2 = shoes.get(1);
            assertEquals("Jordan", s2.getShoeName());
            assertEquals("Red", s2.getShoeColor());
            assertEquals("Sneakers", inv.getAllCategoryNames().get(0));

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
