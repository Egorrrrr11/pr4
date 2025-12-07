package ru.mirea.egor.pr4.atelye;

public class Main {
    public static void main(String[] args) {
        Clothes[] wardrobe = {
                new TShirt(Size.L, 90.99, "Синий"),
                new Pants(Size.S, 75.50, "Черный"),
                new Skirt(Size.M, 60.99, "Белый"),
                new Tie(Size.XS, 30.00, "Серый")
        };

        Atelier atelier = new Atelier();
        atelier.dressWomen(wardrobe);
        System.out.println();
        atelier.dressMan(wardrobe);
    }
}
