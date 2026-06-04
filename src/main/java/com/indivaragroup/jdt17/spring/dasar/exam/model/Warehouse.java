package com.indivaragroup.jdt17.spring.dasar.exam.model;

    public class Warehouse {
    private String name;
    private int stock;

    public Warehouse(String name, int stock){
        this.name = name;
        this.stock = stock;
    }

    public String getName() {
        return name;
    }

    public int getStock() {
        return stock;
    }

    public void  reduceStock(int num){
        this.stock -= num;
    }
}
