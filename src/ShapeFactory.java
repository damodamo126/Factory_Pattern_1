public class ShapeFactory {
    public static Shape getShape(ShapeType type) {
        Shape shape = switch (type) {
            case quadrato -> new Quadrato();
            case cerchio -> new Cerchio();
            case rettangolo -> new Rettangolo();
            default -> null;
        };

        return shape;
    }
}
