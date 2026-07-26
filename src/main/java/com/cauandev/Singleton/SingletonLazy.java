package com.cauandev.Singleton;

/**
 * Versão "preguiçosa" do Singleton
 * Estudando na DIO
 */
public class SingletonLazy {
    private static SingletonLazy instancia;

    private SingletonLazy() { super(); }

    public static SingletonLazy getInstance() {
        if (instancia == null) {
            instancia = new SingletonLazy();
        }

        return instancia;
    }
}
