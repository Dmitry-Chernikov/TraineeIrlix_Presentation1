package com.irlix.app;

public class Frog extends Animal{
    public Frog(){
        super("Лягушка");
    }

    @Override
    public void sayBeforeDeath() {
        System.out.println("Ква Ква!");
    }
}
