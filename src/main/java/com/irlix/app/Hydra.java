package com.irlix.app;

import java.util.List;

/**
 * Create by dmitry on 11.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 11.07.2024
 * @project : mvn-app
 * Класс Hydra
 */
public class Hydra {
    private String name; // Название гидры
    private List<Head> listOfHeads; // Список голов гидры


    public Hydra() {
    }

    /**
     * Конструктор гидры
     * @param name Название гидры
     * @param listOfHeads Список голов гидры
     * */
    public Hydra(String name, List<Head> listOfHeads) {
        this.name = name;
        this.listOfHeads = listOfHeads;
    }

    public String getName() { //
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Head> getListOfHeads() {
        return listOfHeads;
    }

    public void setListOfHeads(List<Head> listOfHeads) {
        this.listOfHeads = listOfHeads;
    }

    public void addHead(Head head) {
        listOfHeads.add(head);
    }

    /**
     * Класс Head - Голова гидры
     * @return Список голов гидры в виде строки
     */
    @Override
    public String toString() {
        int i = 0;
        StringBuilder res = new StringBuilder();
        for (Head head : listOfHeads){
            i++;
            res.append(head.toString().substring(0, 4)).append(i).append(head.toString().substring(4)).append("\n");
        }
        return "Гидра{" + "\nИмя='" + name + '\'' + ", \nГоловы гидры:\n" +  res +'}';
    }
}
