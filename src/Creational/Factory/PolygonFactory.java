package Creational.Factory;

public class PolygonFactory {
    Polygon getPolygon(int sides) throws IllegalArgumentException {
        switch (sides) {
            case 3:
                return new Triangle();
            case 4:
                return new Square();
            case 5:
                return new Pentagon();
            default:
                 throw new IllegalArgumentException();
        }
    }
}
