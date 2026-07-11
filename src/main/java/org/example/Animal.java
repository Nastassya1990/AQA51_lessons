package org.example;

public class Animal {
    protected String name;
    protected static int animalCount;
    public Animal (String name) {
        this.name = name;
        animalCount++;
    }
    public void run(int distance) {
        System.out.println(name + "Пробежал" + distance + "м.");
    }
    public void swim(int distance) {
        System.out.println(name + " проплыл " + distance + " м.");
    }
    public static int getAnimalCount() {
        return animalCount;
    }
}
