package org.example;

public class Comparator {
    public String compare(int firstNumber, int secondNumber) {
        if (firstNumber > secondNumber) {
            return "Первое число больше";
        } else if (firstNumber < secondNumber) {
            return "Второе число больше";
        } else {
            return "Числа равны";
        }
    }

}
