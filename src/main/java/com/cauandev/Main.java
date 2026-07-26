package com.cauandev;

import com.cauandev.Facade.Facade;
import com.cauandev.Singleton.SingletonEager;
import com.cauandev.Singleton.SingletonLazy;
import com.cauandev.Singleton.SingletonLazyHolder;
import com.cauandev.Strategy.*;

public class Main {
    static void main() {

        // Testes Relacionados ao Design Pattern Singleton
        /*SingletonLazy lazy = SingletonLazy.getInstance();
        System.out.println(lazy);
        lazy = SingletonLazy.getInstance();
        System.out.println(lazy);

        SingletonEager eager = SingletonEager.getInstance();
        System.out.println(eager);
        eager = SingletonEager.getInstance();
        System.out.println(eager);

        SingletonLazyHolder holder = SingletonLazyHolder.getInstance();
        System.out.println(holder);
        holder = SingletonLazyHolder.getInstance();
        System.out.println(holder);*/

        // Testes Relacionados ao Design Pattern Strategy
        /*Behavior normal = new NormalBehavior();
        Behavior defensive = new DefensiveBehavior();
        Behavior aggressive = new AggressiveBehavior();

        Robot robot = new Robot();
        robot.setBehavior(normal);

        robot.toMove();
        robot.toMove();

        robot.setBehavior(defensive);

        robot.toMove();

        robot.setBehavior(aggressive);

        robot.toMove();
        robot.toMove();
        robot.toMove();*/

        // Testes Relacionados ao Design Pattern Facade

        Facade facade = new Facade();
        facade.migrarCliente("Meu Legal Jaqueta Filho", "47400-000");
    }
}
