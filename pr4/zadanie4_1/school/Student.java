package ru.mirea.egor.pr4.zadanie4_1.school;

public class Student extends Learner {
    public Student(String name) { super(name); }
    @Override public String getType() { return "Студент"; }
}
