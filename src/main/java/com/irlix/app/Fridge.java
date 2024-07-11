package com.irlix.app;

import java.util.ArrayList;
import java.util.List;

/**
 * @author : Dmitry Chernikov
 * @project : mvn-app
 * Класс Product описывает холодильник
 */
public class Fridge {
    private String model; // модель холодильника
    private List<Product> products; //  список товаров в холодильнике

    /** Конструктор
     * @param model - модель холодильника
     * @param capacity - кол-во товаров в холодильнике
     */
    public Fridge(String model, int capacity) {
        this.model= model;
        this.products = new ArrayList<>(capacity);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model= model;
    }

    public List<Product> getProducts() {
        return this.products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public void addProduct(Product product)  {
        this.products.add(product);
    }

    /** Выводит информацию о холодильнике
     * отображает информация о холодильнике и его продуктах
     */
    public void lookFridge(){
        System.out.println("Холодильник: " + this.model);
        for (Product product : this.products) {
            if ( Dairy.class.equals(product.getClass()) ){ // если это молочная продукция
                System.out.println(product.getName() +", процент жирности: "+ ((Dairy) product).getFatProcenage());  // то выводим информацию о продукте
            }

            if ( Herbal.class.equals(product.getClass()) ){ // если это растительная продукция
                System.out.println(product.getName() +", название дерева: "+ ((Herbal) product).getNameHеrbal());  // то выводим информацию о продукте
            }

        }
    }
}
