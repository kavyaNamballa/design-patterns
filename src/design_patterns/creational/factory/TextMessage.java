package design_patterns.creational.factory;

public class TextMessage extends Message {
    @Override
    public String getContent() {
        return "Sample Text";
    }
}
