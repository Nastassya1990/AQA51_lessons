package org.example;

public class Main {

    public static void main(String[] args) {
                String[][] array = {
                        {"1", "2", "3", "4"},
                        {"5", "6", "7", "8"},
                        {"9", "10", "10", "12"},
                        {"13", "14", "15", "16"}
                };

                try {

                    int result = sumArray(array);

                    System.out.println("Сумма = " + result);

                } catch (MyArraySizeException e) {

                    System.out.println("Ошибка размера массива!");
                    System.out.println(e.getMessage());

                } catch (MyArrayDataException e) {

                    System.out.println("Ошибка данных массива!");
                    System.out.println(e.getMessage());

                }

                try {

                    int[] numbers = {1, 2, 3};

                    System.out.println(numbers[5]);

                } catch (ArrayIndexOutOfBoundsException e) {

                    System.out.println("Ошибка! Выход за пределы массива.");

                }

            }

            public static int sumArray(String[][] array)
                    throws MyArraySizeException, MyArrayDataException {

                // Проверяем количество строк
                if (array.length != 4) {
                    throw new MyArraySizeException("Массив должен быть размером 4х4.");
                }

                // Проверяем количество столбцов
                for (int i = 0; i < array.length; i++) {

                    if (array[i].length != 4) {
                        throw new MyArraySizeException("Массив должен быть размером 4х4.");
                    }

                }

                int sum = 0;

                // Проходим по всем элементам массива
                for (int i = 0; i < array.length; i++) {

                    for (int j = 0; j < array[i].length; j++) {

                        try {

                            sum += Integer.parseInt(array[i][j]);

                        } catch (NumberFormatException e) {

                            throw new MyArrayDataException(
                                    "Неверные данные в ячейке [" + i + "][" + j + "] : "
                                            + array[i][j]);

                        }

                    }

                }

                return sum;
            }
}

