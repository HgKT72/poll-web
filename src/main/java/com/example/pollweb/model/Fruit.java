package com.example.pollweb.model;

public class Fruit {

    private int fruitId;
    private String name;
    private int voteCount;
    private double rate;

    public Fruit(){}

    //생성자
    public Fruit(int fruitId, String name, int voteCount, double rate) {
        this.fruitId = fruitId;
        this.name = name;
        this.voteCount = voteCount;
        this.rate = rate;
    }

    //getter, setter
    public int getFruitId() {
        return fruitId;
    }

    public void setFruitId(int fruitId) {
        this.fruitId = fruitId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
}
