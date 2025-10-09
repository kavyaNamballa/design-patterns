package design_patterns.structural.bridge;

public class Assemble implements Workshop {
    @Override
    public void work() {
        System.out.println("Assemble work going on");
    }
}
