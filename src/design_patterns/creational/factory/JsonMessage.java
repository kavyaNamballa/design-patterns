package design_patterns.creational.factory;

public class JsonMessage extends Message {
    @Override
    public String getContent() {
        return "{\"JSON\":[]}";
    }
}
