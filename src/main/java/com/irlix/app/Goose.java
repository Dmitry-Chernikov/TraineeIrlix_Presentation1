package com.irlix.app;

public class Goose extends Animal {
    public Goose() {
        super("Гусь");
    }
    
    @Override
    public void sayBeforeDeath() {
        System.out.println("Кря Кря!");
    }
}
