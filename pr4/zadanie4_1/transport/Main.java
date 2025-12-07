package ru.mirea.egor.pr4.zadanie4_1.transport;

public class Main {
    public static void main(String[] args) {
        Transport car = new Car(120, 0.4);
        Transport airplane = new Airplane(620, 4);
        Transport train = new Train(70, 0.2);
        Transport ship = new Ship(25, 0.8);

        double distance = 1000; // расстояние в км
        double weight = 2000; // вес в кг

        System.out.printf("Автомобиль: Время: %.2f ч, Стоимость: %.2f%n",
                car.calculateTime(distance),
                car.calculateCost(distance, weight));
        System.out.printf("Самолет: Время: %.2f ч, Стоимость: %.2f%n",
                airplane.calculateTime(distance),
                airplane.calculateCost(distance, weight));
        System.out.printf("Поезд: Время: %.2f ч, Стоимость: %.2f%n",
                train.calculateTime(distance),
                train.calculateCost(distance, weight));
        System.out.printf("Корабль: Время: %.2f ч, Стоимость: %.2f%n",
                ship.calculateTime(distance),
                ship.calculateCost(distance, weight));
    }
}