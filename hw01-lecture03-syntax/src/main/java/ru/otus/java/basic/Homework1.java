package ru.otus.java.basic;

import java.util.Scanner;

public class Homework1 {

    public static void main(String[] args) {
        methodSelection();
    }

    public static void methodSelection() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите # метода:\n" +
                "0 - запуск всех методов последовательно\n" +
                "1 - greetings\n" +
                "2 - checkSign\n" +
                "3 - selectColor\n" +
                "4 - compareNumbers\n" +
                "5 - addOrSubtractAndPrint\n" +
                "Вы ввели #: ");
        int methodNumber;
        if (scanner.hasNextInt()) {
            methodNumber = scanner.nextInt();
        } else {
            System.out.println("Это не целое число. Перезапустите программу и ведите целое # метода от 0 до 5\n" +
                    "0 - запуск всех методов последовательно\n" +
                    "1 - greetings\n" +
                    "2 - checkSign\n" +
                    "3 - selectColor\n" +
                    "4 - compareNumbers\n" +
                    "5 - addOrSubtractAndPrint");
            return;
        }

        if (methodNumber == 0) {
            greetings();
            checkSign((int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10);
            selectColor();
            compareNumbers();
            addOrSubtractAndPrint((int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10, Math.random() < 0.5);
        } else if (methodNumber == 1) {
            greetings();
        } else if (methodNumber == 2) {
            checkSign((int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10);
        } else if (methodNumber == 3) {
            selectColor();
        } else if (methodNumber == 4) {
            compareNumbers();
        } else if (methodNumber == 5) {
            addOrSubtractAndPrint((int) (Math.random() * 21) - 10, (int) (Math.random() * 21) - 10, Math.random() < 0.5);
        } else {
            System.out.println("Этот номер не соответствует ни одному методу. Перезапустите программу, и вВведите # метода\n" +
                    "0 - запуск всех методов последовательно\n" +
                    "1 - greetings\n" +
                    "2 - checkSign\n" +
                    "3 - selectColor\n" +
                    "4 - compareNumbers\n" +
                    "5 - addOrSubtractAndPrint");
        }
    }

    public static void greetings() {
        System.out.println("\nМетод: greetings\n");

        System.out.println("Hello\nWorld\nfrom\nJava\n");
    }

    public static void checkSign(int a, int b, int c) {
        System.out.println("\nМетод: checkSign\nЗначения: a = " + a + ", b = " + b + ", c = " + c + "\n");

        if (a + b + c >= 0) {
            System.out.println("Сумма положительная\n");
        } else {
            System.out.println("Сумма отрицательная\n");
        }
    }

    public static void selectColor() {
        int data = (int) (Math.random() * 61) - 30;
        System.out.println("\nМетод: selectColor\nЗначение: data = " + data + "\n");

        if (data <= 10) {
            System.out.println("Красный\n");
        } else if (data <= 20) {
            System.out.println("Желтый\n");
        } else {
            System.out.println("Зеленый\n");
        }
    }

    public static void compareNumbers() {
        int a = (int) (Math.random() * 201) - 100;
        int b = (int) (Math.random() * 201) - 100;
        System.out.println("\nМетод: compareNumbers\nЗначения: a = " + a + ", b = " + b + "\n");

        if (a >= b) {
            System.out.println("a >= b\n");
        } else {
            System.out.println("a < b\n");
        }
    }

    public static void addOrSubtractAndPrint(int initValue, int delta, boolean increment) {
        System.out.println("\nМетод: addOrSubtractAndPrint\nЗначения: initValue = " + initValue + ", delta = " + delta + ", increment = " + increment + "\n");

        if (increment) {
            initValue += delta;
        } else {
            initValue -= delta;
        }
        System.out.println("initValue = " + initValue + "\n");
    }
}
