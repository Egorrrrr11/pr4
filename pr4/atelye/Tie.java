package ru.mirea.egor.pr4.atelye;

public class Tie extends Clothes implements MenClothing{
    public Tie(Size size, double price, String color) {
        super(size, price, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Одеваем мужчину в галстук: " + this);
    }
}