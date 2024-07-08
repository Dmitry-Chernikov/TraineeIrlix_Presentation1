package com.irlix.app;

public class Herbal extends Product{
    private String nameHarbal;

    public Herbal(String nameProduct, String nameHarbal) {
        super(nameProduct);
        this.nameHarbal = nameHarbal;
    }

    public String getNameHarbal() {
        return nameHarbal;
    }

    public void setNameHarbal(String nameHarbal) {
        this.nameHarbal = nameHarbal;
    }
}
