package ru.mirea.egor.pr4.zadanie4_1.phone;

public class Phone {
    private String number;
    private String model;
    private double weight;

    public Phone() {
        this.number = "unknown";
        this.model = "unknown";
        this.weight = 0.0;
    }

    public Phone(String number, String model) {
        this(number, model, 0.0);
    }

    public Phone(String number, String model, double weight) {
        this.number = number;
        this.model = model;
        this.weight = weight;
    }

    // Геттеры
    public String getNumber() {
        return number;
    }

    public String getModel() {
        return model;
    }

    public double getWeight() {
        return weight;
    }

    public void receiveCall(String callerName) {
        System.out.println("Звонит " + callerName);
    }

    public void receiveCall(String callerName, String callerNumber) {
        System.out.println("Звонит " + callerName + " (номер: " + callerNumber + ")");
    }

    public void sendMessage(String... phoneNumbers) {
        System.out.print("Отправка сообщения на номера: ");
        for (String number : phoneNumbers) {
            System.out.print(number + " ");
        }
        System.out.println();
    }

    @Override
    public String toString() {
        return "Phone{number='" + number + "', model='" + model + "', weight=" + weight + "}";
    }
}