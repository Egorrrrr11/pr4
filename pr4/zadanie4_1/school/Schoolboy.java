package ru.mirea.egor.pr4.zadanie4_1.school;

public class Schoolboy extends Learner {
    public Schoolboy(String name) { super(name); }
    @Override public String getType() { return "Школьник"; }
}