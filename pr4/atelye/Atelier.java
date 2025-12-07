package ru.mirea.egor.pr4.atelye;

public class Atelier {
    public void dressWomen(Clothes[] clothesArray) {
        System.out.println("Женская одежда:");
        for (Clothes clothes : clothesArray) {
            if (clothes instanceof WomenClothing) {
                ((WomenClothing) clothes).dressWomen();
            }
        }
    }

    public void dressMan(Clothes[] clothesArray) {
        System.out.println("Мужская одежда:");
        for (Clothes clothes : clothesArray) {
            if (clothes instanceof MenClothing) {
                ((MenClothing) clothes).dressMan();
            }
        }
    }
}