package ru.mirea.egor.pr4.zadanie4_1.abstrakt;

public class Bed extends Furniture{
    private double price;

    public Bed(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Bed{" + super.toString() +
                ", price=" + price +
                '}';
    }
}