package org.example;

public class Sheep extends Animal{
    public Sheep(String name) {
        super(name);
    }

    @Override
    public void talk() {
        System.out.println("Beeee");
    }
}
