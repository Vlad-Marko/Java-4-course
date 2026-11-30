package org.druzhytskyi3;

import druzhytskyi3.app.src.main.java.org.druzhytskyi3.Americano;
import druzhytskyi3.app.src.main.java.org.druzhytskyi3.Cappuccino;
import druzhytskyi3.app.src.main.java.org.druzhytskyi3.Latte;

public class Main {
    public static void main(String[] args) {
        //1 задача
        System.out.println("hello world! 1 Задача");
        CoffeeDrink coffeeDrink = new CoffeeDrink("Капучіно",100,40.0,40);
        System.out.println(coffeeDrink.getDescription());
        System.out.println();

        //2 задача
        System.out.println("2 Задача");
        CoffeeDrink Latte = new Latte("Лате", 80, 30.0, 50, 20);
        System.out.println(Latte.getDescription());
        CoffeeDrink Cappuccino = new Cappuccino("Капучино", 80, 30.0, 50, 20);
        System.out.println(Cappuccino.getDescription());
        CoffeeDrink Americano = new Americano("Американо", 80, 30.0, 50, 20);
        System.out.println(Americano.getDescription());
        System.out.println();


        //3задача

        System.out.println();
        System.out.println("3 задача");
        System.out.println();
        CoffeeDrink[] drinks = {
                new Latte("Латте", 300, 65.0, 70, 150),
                new Cappuccino("Капучино", 200, 60.0, 65, 3),
                new Americano("Американо", 250, 45.0, 80, 180)
        };

        for (CoffeeDrink drink : drinks) {
            // тут має бути ваш код: виведіть drink.getDescription() на консоль
            System.out.println(drink.getDescription());
            System.out.println();
        }

    }
}
