package com.xwstx;

public class Main {
    public static void main(String[] args) {
        hello();
        sum();
        output();
        string();
    }


    //Написать программу, выводящую ваше имя, возраст и город.

    public static void hello() {
        String name = "Egor";
        String city = "Minsk";
        int age = 22;

        System.out.printf("Hello %s from %s, you are %d years old.%n", name, city, age);
    }
    //Написать программу, считающую сумму двух чисел.

    public static void sum() {
        int a = 2;
        int b = 3;

        System.out.printf("Сумма a и b равна %d%n", a + b);
    }
    //Написать программу, которая:
    //объявляет переменные разных примитивных типов
    //присваивает им значения
    //выводит значения на экран

    private static void output() {
        int a = 2;
        String s = "abc";
        char c = 'c';
        double d = 3.14;
        float f = 3.14f;
        long l = 1234567890L;

        System.out.printf("int a = %d%n", a);
        System.out.printf("String s = %s%n", s);
        System.out.printf("char c = %c%n", c);
        System.out.printf("double d = %f%n", d);
        System.out.printf("float f = %f%n", f);
        System.out.printf("long l = %d%n", l);
    }

    //Создать несколько строк и посмотреть разницу между:
    //конкатенацией +
    //конкатенацией через String.format
    private static void string() {
        String str = "Hello";
        String name = "Egor";

        String result1 = str + ", " + name; // Прямая конкатенация
        String result2 = String.format("%s, %s", str, name); // Форматирование

        System.out.println(result1);
        System.out.println(result2);
    }
}