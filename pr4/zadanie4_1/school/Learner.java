package ru.mirea.egor.pr4.zadanie4_1.school;

abstract class Learner {
    protected String name;

    public Learner(String name) {
        this.name = name;
    }

    public abstract String getType();
}
