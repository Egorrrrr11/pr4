package ru.mirea.egor.pr4.zadanie4_1.person;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person();
        Person person2 = new Person("Вадим Трубный", 25);

        System.out.println(person1);
        System.out.println(person2);

        person1.move();
        person1.talk();

        person2.move();
        person2.talk();
    }
}