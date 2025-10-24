// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

package persistence;

import model.Inventory;
import model.Shoe;
import model.Category;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

// Represents a reader that reads Inventory data from JSON file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from given source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads Inventory from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Inventory read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseInventory(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();
    }

    // EFFECTS: parses Inventory from JSON object
    private Inventory parseInventory(JSONObject jsonObject) {
        Inventory inv = new Inventory();
        addShoes(inv, jsonObject);
        addCategories(inv, jsonObject);
        return inv;
    }

    // MODIFIES: inv
    // EFFECTS: parses shoes from JSON and adds them to inventory
    private void addShoes(Inventory inv, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("shoes");
        for (Object obj : jsonArray) {
            JSONObject nextShoe = (JSONObject) obj;
            String name = nextShoe.getString("name");
            int size = nextShoe.getInt("size");
            String color = nextShoe.getString("color");
            int quantity = nextShoe.getInt("quantity");
            String location = nextShoe.getString("location");
            boolean isSoldOut = nextShoe.getBoolean("isSoldOut");
            String categoryName = nextShoe.getString("category");

            inv.addShoe(name, size, color, quantity, location, categoryName);
        }
    }

    // MODIFIES: inv
    // EFFECTS: parses categories from JSON and adds them to inventory
    private void addCategories(Inventory inv, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("categories");
        for (Object obj : jsonArray) {
            JSONObject catObj = (JSONObject) obj;
            String name = catObj.getString("name");
            Category category = new Category(name);
            JSONArray shoesArray = catObj.getJSONArray("shoes");
            for (Object s : shoesArray) {
                category.insertShoe((String) s);
            }
            inv.addCategory(category);
        }
    }
}
