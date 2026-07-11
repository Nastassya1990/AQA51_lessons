package org.example;

public class Plate {
    private int food;

    public Plate(int food) {
        this.food = food;
    }

    public boolean decreaseFood(int amount) {

        if (food >= amount) {
            food -= amount;
            System.out.println("Кот съел " + amount + " еды.");
            return true;
        } else {
            System.out.println("Недостаточно еды в миске.");
            return false;
        }
    }

    public void info() {
        System.out.println("В миске осталось: " + food);
    }
    public void addFood(int amount) {
        food += amount;
    }
}
