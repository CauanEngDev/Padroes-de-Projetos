package com.cauandev.Singleton;

/**
 * Singleton com classe aninhada
 * Estudando pela DIO
 */
public class SingletonLazyHolder {

    private static class InstanceHolder {
        public static SingletonLazyHolder instancia = new SingletonLazyHolder();
    }

    private SingletonLazyHolder() { super(); }

    public static SingletonLazyHolder getInstance() {
        return InstanceHolder.instancia;
    }
}
