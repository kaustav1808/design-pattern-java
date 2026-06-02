package Creational.AbstractFactory.Modern;

public class Chair implements Creational.AbstractFactory.Chair{
    @Override
    public void sitOn() {
        System.out.println("Sitting on a modern chair");
    }
    @Override
    public void standOn() {
        System.out.println("Standing on a modern chair");
    }
}
