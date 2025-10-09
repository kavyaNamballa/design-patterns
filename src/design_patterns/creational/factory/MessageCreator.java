package design_patterns.creational.factory;

// abstract factory method
public abstract class MessageCreator {
    public Message getMessage() {
        Message message = createMessage();
        // in having abstract factory is for to perform additional operations
        message.addDefaultHeaders();
        message.encrypt();
        return message;
    }
    public abstract Message createMessage();

}
