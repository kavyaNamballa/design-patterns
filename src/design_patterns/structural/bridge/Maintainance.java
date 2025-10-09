package design_patterns.structural.bridge;

public class Maintainance implements Workshop {
    @Override
    public void work() {
        System.out.println("Maintainance work going on");
    }
}
