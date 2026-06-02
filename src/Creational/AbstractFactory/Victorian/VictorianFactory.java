package Creational.AbstractFactory.Victorian;

import Creational.AbstractFactory.AbstractFurniture;

public class VictorianFactory implements AbstractFurniture {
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
