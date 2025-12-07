package ru.mirea.egor.pr4.zadanie4_1.matrix;

public class Main {
    public static void main(String[] args) {
        double[][] data1 = {{1.0, 2.0}, {3.0, 4.0}};
        double[][] data2 = {{5.0, 6.0}, {7.0, 8.0}};

        Matrix m1 = new Matrix(data1);
        Matrix m2 = new Matrix(data2);

        System.out.println("Матрица 1:");
        m1.print();

        System.out.println("Матрица 2:");
        m2.print();

        Matrix sum = m1.add(m2);
        System.out.println("Сумма:");
        sum.print();

        Matrix product = m1.multiply(2.0);
        System.out.println("Умножение на 2:");
        product.print();

        Matrix mult = m1.multiply(m2);
        System.out.println("Умножение матриц:");
        mult.print();
    }
}