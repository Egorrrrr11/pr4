package ru.mirea.egor.pr4.zadanie4_1.employer;

public class Main {
    public static void main(String[] args) {
        Employer[] staff = {
                new Employer("Оксана", "Дегунина", 640_000),
                new Manager("Алексей", "Самойлов", 750_000, 210_000)
        };

        for (Employer e : staff) {
            System.out.println(e + " доход: " + e.getIncome());
        }
    }
}