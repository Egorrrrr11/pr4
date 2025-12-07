package ru.mirea.egor.pr4.zadanie4_1.abstrakt;

public abstract class Furniture {
    protected String material;
    protected String color;

    public Furniture(String material, String color) {
        this.material = material;
        this.color = color;
    }

    public abstract double getPrice();

    @Override
    public String toString() {
        return "Furniture{" +
                "material='" + material + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}