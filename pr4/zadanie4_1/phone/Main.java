package ru.mirea.egor.pr4.zadanie4_1.phone;

public class Main {
    public static void main(String[] args) {
        Phone phone1 = new Phone();
        Phone phone2 = new Phone("915-265-3390", "iPhone 17");
        Phone phone3 = new Phone("925-773-1245", "Xiaomi 17 Ultra", 0.15);

        System.out.println(phone1);
        System.out.println(phone2);
        System.out.println(phone3);

        phone1.receiveCall("Дмитрий");
        phone2.receiveCall("Анастасия", "985-563-7771");
        phone3.sendMessage("964-342-7973", "982-465-3126", "928-132-6725");
    }
}