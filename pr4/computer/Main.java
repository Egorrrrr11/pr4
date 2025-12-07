package ru.mirea.egor.pr4.computer;

public class Main {
    public static void main(String[] args) {
        Processor intelCore = new Processor("Intel Core i9-14900K", 24, 6.0);
        Memory ddr5 = new Memory(64, "DDR5");
        Monitor asus = new Monitor("ASUS ROG G55P", 2560, 1440, 27.0);

        Computer myComputer = new Computer(Brand.ASUS, intelCore, ddr5, asus);
        System.out.println(myComputer);
    }
}