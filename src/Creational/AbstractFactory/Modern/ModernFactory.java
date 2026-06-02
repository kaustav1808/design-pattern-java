package Creational.AbstractFactory.Modern;

import Creational.AbstractFactory.AbstractFurniture;

public class ModernFactory implements AbstractFurniture {
    @Override
    public Table getTable() {
        return new Table();
    }
    @Override
    public Chair getChair() {
        return new Chair();
    }
    @Override
    public Sofa getSofa() {
        return new Sofa();
    }
}
