package design_patterns.factory;

public class TextMessage extends Message {
    @Override
    public String getContent() {
        return "Sample Text";
    }
}
