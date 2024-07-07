package com.irlix.app;

public class Goat extends Animal{
    public Goat() {
        super("Козёл");
    }
    @Override
    public void sayBeforeDeath() {
        System.out.println("Бееееее!");
    }
}
