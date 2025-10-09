package design_patterns.creational.prototype;

public class ShapeClient {
    private Shape shapePrototype;
    public ShapeClient(Shape shapePrototype) {
        this.shapePrototype = shapePrototype;
    }
    public Shape createShape() {
        return shapePrototype.clone();
    }
}
