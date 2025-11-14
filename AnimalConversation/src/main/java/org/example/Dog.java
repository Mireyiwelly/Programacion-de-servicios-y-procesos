package org.example;

public class Dog extends Animal{

    public Dog(String name) {
        super(name);
    }

    @Override
    public void talk() {
        System.out.println("Wof Wof");
    }
}
