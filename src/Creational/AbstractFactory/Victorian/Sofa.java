package Creational.AbstractFactory.Victorian;

public class Sofa implements Creational.AbstractFactory.Sofa{
    @Override
    public void sitOn() {
        System.out.println("Sitting on a victorian sofa");
    }
    @Override
    public void standOn() {
        System.out.println("Standing on a victorian sofa");
    }
}
