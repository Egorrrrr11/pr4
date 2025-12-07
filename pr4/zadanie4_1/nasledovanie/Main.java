package ru.mirea.egor.pr4.zadanie4_1.nasledovanie;

public class Main {
    public static void main(String[] args) {
        Shape s1 = new Circle(5.5, "RED", false); // Upcast
        System.out.println(s1);
        System.out.println("Площадь: " + s1.getArea());
        System.out.println("Периметр: " + s1.getPerimeter());
        System.out.println("Цвет: " + s1.getColor());
        System.out.println("Заполнено: " + s1.isFilled());

        Circle c1 = (Circle) s1;
        System.out.println(c1);
        System.out.println("Радиус: " + c1.getRadius());

        Shape s3 = new Rectangle(1.0, 2.0, "RED", false); // Upcast
        System.out.println(s3);
        System.out.println("Площадь: " + s3.getArea());
        System.out.println("Периметр: " + s3.getPerimeter());
        System.out.println("Цвет: " + s3.getColor());

        Rectangle r1 = (Rectangle) s3;
        System.out.println(r1);
        System.out.println("Ширина: " + r1.getWidth());
        System.out.println("Длина: " + r1.getLength());

        Shape s4 = new Square(6.6); // Upcast
        System.out.println(s4);
        System.out.println("Площадь: " + s4.getArea());
        System.out.println("Цвет: " + s4.getColor());

        Rectangle r2 = (Rectangle) s4;
        System.out.println(r2);
        System.out.println("Площадь: " + r2.getArea());
        System.out.println("Цвет: " + r2.getColor());
        System.out.println("Ширина: " + r2.getWidth());
        System.out.println("Длина: " + r2.getLength());

        Square sq1 = (Square) r2;
        System.out.println(sq1);
        System.out.println("Площадь: " + sq1.getArea());
        System.out.println("Цвет: " + sq1.getColor());
        System.out.println("Сторона: " + sq1.getSide());
        System.out.println("Ширина: " + sq1.getWidth());
        System.out.println("Длина: " + sq1.getLength());
    }
}