package Creational.AbstractFactory.Victorian;

public class Table implements Creational.AbstractFactory.Table {
    @Override
    public void sitOn() {
        System.out.println("Sitting on a victorian table");
    }
    @Override
    public void standOn() {
        System.out.println("Standing on a victorian table");
    }
}
