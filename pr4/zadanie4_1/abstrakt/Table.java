package ru.mirea.egor.pr4.zadanie4_1.abstrakt;

public class Table extends Furniture{
    private double price;

    public Table(String material, String color, double price) {
        super(material, color);
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Table{" + super.toString() +
                ", price=" + price +
                '}';
    }
}