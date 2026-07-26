package com.cauandev.Strategy;

public class NormalBehavior implements Behavior{

    @Override
    public void toMove() { System.out.println("Movendo-se Normalmente!"); }
}
