package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import model.Inventory;
import org.json.JSONObject;
import java.io.*;

// Represents a writer that writes Inventory data to file as JSON
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if file cannot be opened
    public void open() throws FileNotFoundException {
        
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of inventory to file
    public void write(Inventory inv) {

    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {

    }
}