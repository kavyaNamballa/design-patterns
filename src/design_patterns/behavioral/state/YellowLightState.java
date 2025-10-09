package design_patterns.behavioral.state;

public class YellowLightState implements TrafficLightState {
    @Override
    public void handleRequest(TrafficLightContext context) {
        System.out.println("Yellow Light: Cars must wait");
        context.setState(new GreenLightState());
    }
}
