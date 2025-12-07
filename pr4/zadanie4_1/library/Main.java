package ru.mirea.egor.pr4.zadanie4_1.library;

public class Main {
    public static void main(String[] args) {
        Reader r = new Reader("Коваленко Г.Д.", "771", "Экономический Факультет", "23.09.2001", "925-344-21-77");

        r.takeBook(3);
        r.takeBook("Учебник экономики", "Автобиография", "Справочник");

        Book b1 = new Book("Приключения", "Колбасов Д.В.");
        Book b2 = new Book("Словарь", "Водянов К.К");
        r.takeBook(b1, b2);

        r.returnBook(2);
        r.returnBook("Учебник экономики", "Словарь");
        r.returnBook(b1, b2);
    }
}