package ru.mirea.egor.pr4.seasons;

public class Main {
    public static void main(String[] args) {
        Season favoriteSeason = Season.SUMMER;
        System.out.println("Мое любимое время года: " + favoriteSeason);
        printSeasonGreeting(favoriteSeason);
        System.out.println("\nВсе времена года:");
        for (Season season : Season.values()) {
            System.out.println(season);
        }
    }

    public static void printSeasonGreeting(Season season) {
        switch (season) {
            case WINTER:
                System.out.println("Я люблю зиму");
                break;
            case SPRING:
                System.out.println("Я люблю весну");
                break;
            case SUMMER:
                System.out.println("Я люблю лето");
                break;
            case AUTUMN:
                System.out.println("Я люблю осень");
                break;
        }
    }
}
