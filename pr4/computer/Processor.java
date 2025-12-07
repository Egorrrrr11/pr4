package ru.mirea.egor.pr4.computer;

public class Processor {
    private String model;
    private int cores;
    private double frequency; // GHz

    public Processor(String model, int cores, double frequency) {
        this.model = model;
        this.cores = cores;
        this.frequency = frequency;
    }

    // Геттеры
    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getFrequency() {
        return frequency;
    }

    @Override
    public String toString() {
        return "Процессор: " + model + ", Ядер: " + cores + ", Частота: " + frequency + " GHz";
    }
}