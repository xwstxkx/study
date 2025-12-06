package com.xwstx.exercises;

import java.util.Scanner;

public class Day2 {

    //Написать программу, которая:
    //считывает два числа,
    //сравнивает их,
    //выводит: "a > b", "a == b" или "a < b"
    public String compare() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первое число (a): ");
        int a = sc.nextInt();
        System.out.println("Введите второе число (b): ");
        int b = sc.nextInt();
        if (a == b) {
            return ("a==b");
        } else if (a < b) {
            return ("a<b");
        } else {
            return ("a>b");
        }
    }

    //Программа, спрашивающая имя и проверяющая длину строки:
    //Если длина имени < 3 — "Имя слишком короткое".
    //= 3 — "Имя корректно".
    public String nameCheck() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите имя: ");
        String name = sc.nextLine();
        if (name.length()<3) {
            return "Имя слишком короткое";
        } else {
            return "Имя корректно";
        }
    }

    //Написать программу-калькулятор:
    //Пользователь вводит два числа → программа выводит сумму, разность, произведение и остаток.
    public double calculator () {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        double a = sc.nextDouble();

        System.out.println("Введите второе число: ");
        double b = sc.nextDouble();

        System.out.println("Введите желаемую операцию: ");
        System.out.println("+ -> сложение");
        System.out.println("- -> вычитание");
        System.out.println("* -> умножение");
        System.out.println("/ -> деление");
        char ch = sc.next().charAt(0);

        switch (ch) {
            case ('+'):
                return a + b;
            case ('-'):
                return a - b;
            case ('*'):
                return a * b;
            case ('/'):
                return a / b;
            default:
                System.out.println("Неверно указана операция");
        }
        return 0;
    }

    //2. Программа проверки возраста:
    //Если возраст < 18 — вывести "Доступ запрещён".
    //Если 18–60 — "Добро пожаловать".
    //Если > 60 — "Возрастная категория 60+".
    public String ageCheck() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите свой возраст: ");
        int age = sc.nextInt();
        if (age < 18) {
            return "Доступ запрещён";
        } else if (age >= 18 && age <= 60) {
            return "Добро пожаловать";
        } else {
            return "Возрастная категория 60+";
        }
    }
}
