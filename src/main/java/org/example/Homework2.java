package org.example;

public class Homework2 {
    public static void main(String[] args) {
        Product product = new Product(
                "Телефон",
                "10.06.2026",
                "Samsung",
                "Корея",
                999.99,
                true
        );

        product.printInfo();
        {

            Product[] productsArray = new Product[5];

            productsArray[0] = new Product(
                    "Samsung S25 Ultra",
                    "01.02.2025",
                    "Samsung Corp.",
                    "Korea",
                    5599,
                    true
            );

            productsArray[1] = new Product(
                    "iPhone 16 Pro",
                    "10.01.2025",
                    "Apple",
                    "USA",
                    6200,
                    false
            );

            productsArray[2] = new Product(
                    "Xiaomi 15",
                    "15.03.2025",
                    "Xiaomi",
                    "China",
                    3200,
                    true
            );

            productsArray[3] = new Product(
                    "Google Pixel 9",
                    "20.02.2025",
                    "Google",
                    "USA",
                    4800,
                    false
            );

            productsArray[4] = new Product(
                    "Huawei P70",
                    "05.04.2025",
                    "Huawei",
                    "China",
                    4100,
                    true
            );
        }
        Park park = new Park();

        Park.Attraction attraction = park.new Attraction(
                "Американские горки",
                "10:00 - 22:00",
                25.50
        );

        attraction.printInfo();
    }
    }









