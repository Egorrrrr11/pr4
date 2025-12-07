package ru.mirea.egor.pr4.internetmagazin;

import java.util.Scanner;

public class Main {
    private static User currentUser = null;
    private static ShoppingCart cart = new ShoppingCart();

    private static Product[] products = {
            new Product("Монитор", 999.99, Category.ELECTRONICS),
            new Product("Куртка", 19.99, Category.CLOTHING),
            new Product("Унесенные ветром", 29.99, Category.BOOKS)
    };
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            if (currentUser == null) {
                System.out.println("Добро пожаловать в интернет-магазин!");
                System.out.println("1. Вход");
                System.out.println("2. Выход");
                System.out.print("Выберите действие: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // очистить буфер

                if (choice == 1) {
                    loginUser(scanner);
                } else if (choice == 2) {
                    break;
                }
            } else {
                showMenu(scanner);
            }
        }

        System.out.println("До свидания!");
        scanner.close();
    }
    private static void loginUser(Scanner scanner) {
        System.out.print("Логин: ");
        String login = scanner.nextLine();
        System.out.print("Пароль: ");
        String password = scanner.nextLine();

        if ("admin".equals(login) && "admin".equals(password)) {
            currentUser = new User(login, password, UserRole.ADMIN);
            System.out.println("Добро пожаловать, Администратор!");
        } else if ("user".equals(login) && "user".equals(password)) {
            currentUser = new User(login, password, UserRole.USER);
            System.out.println("Добро пожаловать, Пользователь!");
        } else {
            System.out.println("Неверный логин или пароль.");
        }
    }

    private static void showMenu(Scanner scanner) {
        System.out.println("\n=== Меню ===");
        System.out.println("1. Посмотреть каталоги");
        System.out.println("2. Посмотреть товары по категории");
        System.out.println("3. Добавить товар в корзину");
        System.out.println("4. Посмотреть корзину");
        System.out.println("5. Оформить заказ");
        System.out.println("6. Выйти");
        System.out.print("Выберите действие: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // очистить буфер

        switch (choice) {
            case 1:
                showCategories();
                break;
            case 2:
                showProductsByCategory(scanner);
                break;
            case 3:
                addToCart(scanner);
                break;
            case 4:
                cart.showCart();
                break;
            case 5:
                cart.checkout();
                break;
            case 6:
                currentUser = null;
                System.out.println("Вы вышли из системы.");
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    private static void showCategories() {
        System.out.println("Категории:");
        for (Category category : Category.values()) {
            System.out.println("- " + category);
        }
    }

    private static void showProductsByCategory(Scanner scanner) {
        System.out.println("Выберите категорию:");
        for (int i = 0; i < Category.values().length; i++) {
            System.out.println((i + 1) + ". " + Category.values()[i]);
        }
        int choice = scanner.nextInt();
        scanner.nextLine(); // очистить буфер

        if (choice >= 1 && choice <= Category.values().length) {
            Category selectedCategory = Category.values()[choice - 1];
            System.out.println("Товары в категории " + selectedCategory + ":");
            for (Product product : products) {
                if (product.getCategory() == selectedCategory) {
                    System.out.println(product);
                }
            }
        } else {
            System.out.println("Неверная категория.");
        }
    }

    private static void addToCart(Scanner scanner) {
        System.out.println("Доступные товары: ");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i]);
        }
        System.out.print("Выберите номер товара: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // очистить буфер

        if (choice >= 1 && choice <= products.length) {
            cart.addItem(products[choice - 1]);
        } else {
            System.out.println("Неправильный выбор.");
        }
    }
}