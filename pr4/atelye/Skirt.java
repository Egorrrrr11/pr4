package ru.mirea.egor.pr4.atelye;

public class Skirt  extends Clothes implements WomenClothing{
    public Skirt(Size size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressWomen() {
        System.out.println("Одеваем женщину в юбку: " + this);
    }
}