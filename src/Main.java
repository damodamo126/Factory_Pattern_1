public class Main{
    public static void main (String[] args){

        ShapeType type = ShapeType.rettangolo;
        ShapeType type2 = ShapeType.cerchio;
        ShapeType type3 = ShapeType.quadrato;

        Shape shape = ShapeFactory.getShape(type);
        Shape shape2 = ShapeFactory.getShape(type2);
        Shape shape3 = ShapeFactory.getShape(type3);

        shape.draw();
        shape2.draw();
        shape3.draw();
    }
}
