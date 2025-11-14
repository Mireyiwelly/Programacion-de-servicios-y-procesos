package org.example;

public class Company implements Comparable<Company>{
    protected String name;
    protected double money;

    public Company(String name, double money) {
        this.name = name;
        this.money = money;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }
    @Override
    public int compareTo(Company otra) {
        return Double.compare(this.money, otra.money); // Orden natural por dinero
    }

    @Override
    public String toString() {
        return name + " [dinero: " + money + "]";
    }
}
