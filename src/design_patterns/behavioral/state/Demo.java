package design_patterns.behavioral.state;

public class Demo {
    public static void main(String[] args) {
        TrafficLightContext trafficLight = new TrafficLightContext();

        for (int i = 0; i < 6; i++) {
            trafficLight.changeLight();
            System.out.println();
        }
    }
}
