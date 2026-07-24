package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {

    private Map<String, List<String>> phoneBook;

    public PhoneBook() {
        phoneBook = new HashMap<>();
    }
    public void add(String surname, String phone) {

        if (!phoneBook.containsKey(surname)) {
            phoneBook.put(surname, new ArrayList<>());
        }

        phoneBook.get(surname).add(phone);
    }
    public void get(String surname) {

        if (phoneBook.containsKey(surname)) {

            System.out.println("Телефоны для фамилии " + surname + ":");

            for (String phone : phoneBook.get(surname)) {
                System.out.println(phone);
            }

        } else {

            System.out.println("Контакт не найден.");
        }
    }
}