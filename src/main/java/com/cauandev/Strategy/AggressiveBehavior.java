package com.cauandev.Strategy;

public class AggressiveBehavior implements Behavior{

    @Override
    public void toMove() { System.out.println("Movendo-se Agressivamente!"); }
}
