package ru.mirea.egor.pr4.zadanie4_1.abstrakt;

public class Main {
    public static void main(String[] args) {

        FurnitureShop shop = new FurnitureShop();

        Chair chair = new Chair("Steel", "Black", 150.0);
        Chair table1 = new Chair("Wood", "White", 200.0);
        Table table2 = new Table("Glass", "Clear", 300.0);
        Bed bed = new Bed("Wood", "Brown", 500.0);

        shop.addFurniture(chair);
        shop.addFurniture(table1);
        shop.addFurniture(table2);
        shop.addFurniture(bed);

        System.out.println("Ассортимент мебели в магазине:");
        shop.displayFurniture();

        double totalPrice = shop.calculateTotalPrice();
        System.out.printf("Общая стоимость всей мебели: %.2f\n", totalPrice);
    }
}