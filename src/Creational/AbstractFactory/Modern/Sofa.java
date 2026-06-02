package Creational.AbstractFactory.Modern;

public class Sofa implements Creational.AbstractFactory.Sofa {

    @Override
    public void sitOn() {
        System.out.println("Sit on modern sofa");
    }

    @Override
    public void standOn() {
        System.out.println("Stand on modern sofa");
    }
}
