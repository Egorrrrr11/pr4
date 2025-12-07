package ru.mirea.egor.pr4.computer;

public class Memory {
    private int capacityGB; // объем в ГБ
    private String type; // DDR3, DDR4, DDR5 и т.д.

    public Memory(int capacityGB, String type) {
        this.capacityGB = capacityGB;
        this.type = type;
    }

    // Геттеры
    public int getCapacityGB() {
        return capacityGB;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Память: " + capacityGB + " GB " + type;
    }
}