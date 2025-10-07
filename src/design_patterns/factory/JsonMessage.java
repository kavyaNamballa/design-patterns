package design_patterns.factory;

public class JsonMessage extends Message {
    @Override
    public String getContent() {
        return "{\"JSON\":[]}";
    }
}
