package Creational.Factory;

public class FactoryDriver {
    public static void main(String[] args) {
        PolygonFactory factory = new PolygonFactory();

        Polygon polygon = factory.getPolygon(3);

        polygon.draw();

        polygon = factory.getPolygon(4);

        polygon.draw();

        polygon = factory.getPolygon(9);

        polygon.draw();
    }
}
