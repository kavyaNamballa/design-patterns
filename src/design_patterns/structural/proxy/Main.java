package design_patterns.structural.proxy;

public class Main {
    public static void main(String[] args) {
        Internet internet = new ProxyInternet();

        try {
            internet.connectTo("example.com");
            internet.connectTo("abc.com");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            internet.connectTo("stackoverflow.com");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
