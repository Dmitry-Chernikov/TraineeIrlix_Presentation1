package com.irlix.app;

public class Dairy extends Product {
    private double fatProcenage;

    public Dairy(String nameProduct, double procent){
        super(nameProduct);
        this.fatProcenage = procent;
    }
    public double getFatProcenage() {
        return fatProcenage;
    }

    public void setFatProcenage(double fatProcenage) {
        this.fatProcenage = fatProcenage;
    }
}
