package Creational.AbstractFactory.Victorian;

public class Chair implements Creational.AbstractFactory.Chair {
    @Override
    public void sitOn() {
        System.out.println("Sitting on a victorian chair");
    }
    @Override
    public void standOn() {
        System.out.println("Standing on a victorian chair");
    }
}
