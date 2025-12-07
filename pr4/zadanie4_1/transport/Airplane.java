package ru.mirea.egor.pr4.zadanie4_1.transport;

public class Airplane extends Transport {

    public Airplane(double speed, double costPerKm) {
        super(speed, costPerKm);
    }

    @Override
    public double calculateTime(double distance) {
        return distance / speed;
    }

    @Override
    public double calculateCost(double distance, double weight) {
        return distance * costPerKm * (weight / 1000);
    }
}