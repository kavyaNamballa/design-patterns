package design_patterns.structural.bridge;

public class Production implements Workshop {
    @Override
    public void work() {
        System.out.println("Production work going on");
    }
}
