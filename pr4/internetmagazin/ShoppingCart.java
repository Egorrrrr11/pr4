package ru.mirea.egor.pr4.internetmagazin;
import java.util.ArrayList;
import java.util.List;
public class ShoppingCart {
    private List<Product> items;

    public ShoppingCart() {
        this.items = new ArrayList<>();
    }

    public void addItem(Product product) {
        items.add(product);
        System.out.println("Товар добавлен: " + product.getName());
    }

    public void removeItem(Product product) {
        items.remove(product);
        System.out.println("Товар удален: " + product.getName());
    }

    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
            return;
        }
        double total = items.stream().mapToDouble(Product::getPrice).sum();
        System.out.println("Покупка завершена. Сумма: ₽" + total);
        items.clear();
    }

    public void showCart() {
        if (items.isEmpty()) {
            System.out.println("Корзина пуста.");
            return;
        }
        System.out.println("Товары в корзине:");
        for (Product item : items) {
            System.out.println("- " + item);
        }
    }
}