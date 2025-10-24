// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import model.Shoe;
import model.Category;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {

    // EFFECTS: checks that the shoe’s fields match expected values
    protected void checkShoe(String expectedName, int expectedSize, String expectedColor,
                             int expectedQuantity, String expectedLocation,
                             boolean expectedSoldOut, Shoe actualShoe) {

        assertEquals(expectedName, actualShoe.getShoeName());
        assertEquals(expectedSize, actualShoe.getShoeSize());
        assertEquals(expectedColor, actualShoe.getShoeColor());
        assertEquals(expectedQuantity, actualShoe.getShoeQuantity());
        assertEquals(expectedLocation, actualShoe.getShoeLocation());
        assertEquals(expectedSoldOut, actualShoe.isSoldOut());
    }

    // EFFECTS: checks that the category’s name and shoe list size match expected values
    protected void checkCategory(String expectedName, int expectedSize, Category actualCategory) {
        assertEquals(expectedName, actualCategory.getName());
        assertEquals(expectedSize, actualCategory.getSize());
    }
}
