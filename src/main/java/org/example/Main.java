package org.example;

public class Main {

    public static void main(String[] args) {

        Dog dog = new Dog("Бобик");

        dog.run(400);
        dog.run(600);

        dog.swim(8);
        dog.swim(15);

        System.out.println();

        Cat cat = new Cat("Барсик",  10);

        cat.run(150);
        cat.run(250);

        cat.swim(5);

        System.out.println();

        System.out.println("Животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println();


        Plate plate = new Plate(50);

        Cat[] cats = {
                new Cat("Барсик", 10),
                new Cat("Мурзик", 15),
                new Cat("Рыжик", 20),
                new Cat("Снежок", 12)
        };

        for (Cat currentCat : cats) {
            currentCat.eat(plate);
        }

        System.out.println();

        plate.info();

        System.out.println();

        for (Cat currentCat : cats) {
            System.out.println(currentCat.getName() +
                    (currentCat.isFull() ? " сыт" : " голоден"));
        }

        System.out.println();

        plate.addFood(30);

        System.out.println("После добавления еды:");

        plate.info();


        System.out.println();


        Figure[] figures = {
                new Circle(5, "Красный", "Черный"),
                new Rectangle(4, 6, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Желтый", "Зеленый")
        };

        for (Figure figure : figures) {

            figure.printInfo();

            Colorable color = (Colorable) figure;

            System.out.println("Цвет заливки: " + color.getFillColor());
            System.out.println("Цвет границы: " + color.getBorderColor());

            System.out.println("--------------------------");
        }
    }

}