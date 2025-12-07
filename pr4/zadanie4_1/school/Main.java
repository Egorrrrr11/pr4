package ru.mirea.egor.pr4.zadanie4_1.school;

public class Main {
    public static void main(String[] args) {
        Learner[] group = {
                new Schoolboy("Антон"),
                new Student("Марина"),
                new Schoolboy("Александр"),
                new Student("Василий")
        };

        System.out.println("Студенты:");
        for (Learner l : group) {
            if (l instanceof Student) {
                System.out.println(l.name);
            }
        }

        System.out.println("Школьники:");
        for (Learner l : group) {
            if (l instanceof Schoolboy) {
                System.out.println(l.name);
            }
        }
    }
}