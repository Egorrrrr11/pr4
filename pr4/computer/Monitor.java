package ru.mirea.egor.pr4.computer;

public class Monitor {
    private String model;
    private int resolutionWidth;
    private int resolutionHeight;
    private double diagonalInch;

    public Monitor(String model, int resolutionWidth, int resolutionHeight, double diagonalInch) {
        this.model = model;
        this.resolutionWidth = resolutionWidth;
        this.resolutionHeight = resolutionHeight;
        this.diagonalInch = diagonalInch;
    }

    public String getModel() {
        return model;
    }

    public int getResolutionWidth() {
        return resolutionWidth;
    }

    public int getResolutionHeight() {
        return resolutionHeight;
    }

    public double getDiagonalInch() {
        return diagonalInch;
    }

    @Override
    public String toString() {
        return "Монитор: " + model + ", Разрешение: " + resolutionWidth + "x" + resolutionHeight + ", Диагональ: " + diagonalInch + " дюймов";
    }
}