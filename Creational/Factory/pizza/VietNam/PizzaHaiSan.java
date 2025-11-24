package Creational.Factory.pizza.VietNam;

import Creational.Factory.pizza.Pizza;

public class PizzaHaiSan extends Pizza {
    @Override
    public void prepare() {
        this.getBuilder().append("\nChuan bi bot, 4 con ca com, nuoc mam ");
    }

    @Override
    public void bake() {
        this.getBuilder().append("\nNuong trong lo than 20 phut");
    }

    @Override
    public void cut() {
        this.getBuilder().append("\nCat 8 mieng");
    }

    @Override
    public void box() {
        this.getBuilder().append("\nGoi bang giay, bo vao hop");
    }
}