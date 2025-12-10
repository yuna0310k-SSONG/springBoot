package com.example.test;

public class Coffee {
    private String name;
    private Integer price;
    private Integer shots;

    public Coffee(String name, Integer price, Integer shots) {
        this.name = name;
        this.price = price;
        this.shots = shots;
    }
    String change() {
        return this.name + " " + this.price+ " " + this.shots;
    }
}
