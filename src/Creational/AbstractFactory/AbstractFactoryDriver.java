package Creational.AbstractFactory;

import Creational.AbstractFactory.Modern.ModernFactory;
import Creational.AbstractFactory.Victorian.VictorianFactory;

public class AbstractFactoryDriver {
    public static void main(String[] args) {
        AbstractFurniture modernFactory = new ModernFactory();
        Chair chair = modernFactory.getChair();

        chair.standOn();
        chair.sitOn();

        AbstractFurniture victorianFactory = new VictorianFactory();

        Sofa sofa = victorianFactory.getSofa();
        sofa.standOn();
    }
}
