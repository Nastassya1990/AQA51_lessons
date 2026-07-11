package org.example;

public class Cat extends Animal{
    private int appetite;
    protected boolean isFull;
    private static int catCount;
    public Cat (String name, int i) {
        super(name);
        this.appetite = appetite;
        this.isFull = false;
        catCount++;
    }
    @Override
    public void run(int distance) {

        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }
    public static int getCatCount() {
        return catCount;
    }
    public String getName() {
        return name;
    }
    public void eat(Plate plate) {

        if (plate.decreaseFood(appetite)) {
            isFull = true;
        };


    }
    public boolean isFull() {
        return isFull;
    }

}
