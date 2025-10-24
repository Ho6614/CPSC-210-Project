package persistence;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

import org.json.JSONObject;

// Interface for objects that can be written to JSON
public interface Writable {
    // EFFECTS: returns as a JSONObject
    JSONObject toJson();
}
