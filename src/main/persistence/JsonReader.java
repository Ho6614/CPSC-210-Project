package persistence;

import model.Inventory;
import java.io.IOException;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads Inventory data from JSON file
public class JsonReader {
    private String source;

    // Effects: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;   
    }

    // EFFECTS : reads Inventory from file and returns it
    // throws IOException if an error occurs reading data from file
    public Inventory read() throws IOException {
        return null;
    }
}
