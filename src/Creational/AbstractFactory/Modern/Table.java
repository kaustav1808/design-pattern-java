package Creational.AbstractFactory.Modern;

public class Table implements Creational.AbstractFactory.Table {
   @Override
    public void sitOn() {
        System.out.println("Sitting on a modern table");
    }
    @Override
    public void standOn() {
        System.out.println("Standing on a modern table");
    }
}
