package design_patterns.creational.factory;

public class Client {
    public static void main(String[] args) {
        printMessage(new JsonMessageCreator());
        printMessage(new TextMessageCreator());
    }
    public static void printMessage(MessageCreator messageCreator) {
        Message msg = messageCreator.createMessage();
        System.out.println(msg.getContent());
    }
}

/**
 * How factory design pattern is different from simple factory pattern?
 * delegates the creation of objects to the subclasses. It is useful when there is a chance of adding more subclasses,
 * then we need to keep changing the factory class that's why we can make use of factory design pattern
 */
