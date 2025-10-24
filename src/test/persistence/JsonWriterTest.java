// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import model.Inventory;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import java.io.FileNotFoundException;
import java.io.IOException;
import static org.junit.jupiter.api.Assertions.*;


@ExcludeFromJacocoGeneratedReport
public class JsonWriterTest {

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException expected");
        } catch (FileNotFoundException e) {
            // pass
        }
    }

    @Test
    public void testWriterAndReaderIntegration() {
        try {
            Inventory inv = new Inventory();
            inv.addShoe("AirMax", 42, "Black", 5, "A1", "Sneakers");
            inv.addShoe("Jordan", 43, "Red", 2, "B2", "Sneakers");

            JsonWriter writer = new JsonWriter("./data/testWriterInventory.json");
            writer.open();
            writer.write(inv);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterInventory.json");
            Inventory loaded = reader.read();

            assertEquals(2, loaded.getAllShoes().size());
            assertTrue(loaded.getAllCategoryNames().contains("Sneakers"));
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
