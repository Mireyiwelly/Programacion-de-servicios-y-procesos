package org.example;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        arrayList();
        linkedList();
    }

    public static void linkedList()
    {
        LinkedList<Double> items = new LinkedList<>();
        double numero = Math.random();
        Instant start = Instant.now();
        // Some operation with ArrayList or LinkedList

        for(int i = 0; i < 100000; i++)
            items.add(0,numero);

        Instant end = Instant.now();
        Duration dur = Duration.between(start, end);
        System.out.printf("LinkedList: The operation ... takes: %dms\n", dur.toMillis());

        Instant start1 = Instant.now();
        // Some operation with ArrayList or LinkedList

        for(int i = 0; i < 50000; i ++)
            items.remove(0);

        Instant end1 = Instant.now();
        Duration dur1 = Duration.between(start1, end1);
        System.out.printf("LinkedList: The operation Delete the first 50.000 items takes: %dms\n", dur1.toMillis());

        Instant start2 = Instant.now();
        // Some operation with ArrayList or LinkedList
        int pos;
        for(int i = 0; i < 50000; i++)
        {
            pos = (int)(Math.random()*(50000+i));
            items.add(pos, numero);
        }


        Instant end2 = Instant.now();
        Duration dur2 = Duration.between(start2, end2);
        System.out.printf("LinkedList: The operation Add 50.000 random items in random positions. takes: %dms\n", dur2.toMillis());

        Instant start3 = Instant.now();
        // Some operation with ArrayList or LinkedList

        for(int i = 0; i < 100000; i++)
        {
            pos = (int)(Math.random()*(100000-i));
            items.remove(pos);
        }

        Instant end3 = Instant.now();
        Duration dur3 = Duration.between(start3, end3);
        System.out.printf("LinkedList: The operation Delete 50.000 items from random positions. takes: %dms\n", dur3.toMillis());
    }

    public static void arrayList(){
        Instant start = Instant.now();
        // Some operation with ArrayList or LinkedList

        double numero = Math.random();
        ArrayList<Double> items= new ArrayList<>();
        for(int i = 0; i < 100000; i++)
            items.add(0,numero);

        Instant end = Instant.now();
        Duration dur = Duration.between(start, end);
        System.out.printf("ArrayList: The operation Add 100.000 (double) random items takes: %dms\n", dur.toMillis());
        Instant start1 = Instant.now();
        // Some operation with ArrayList or LinkedList

        for(int i = 0; i < 50000; i ++)
            items.remove(0);

        Instant end1 = Instant.now();
        Duration dur1 = Duration.between(start1, end1);
        System.out.printf("ArrayList: The operation Delete the first 50.000 items takes: %dms\n", dur1.toMillis());

        Instant start2 = Instant.now();
        // Some operation with ArrayList or LinkedList


        int pos;
        for(int i = 0; i < 50000; i++)
        {
            pos = (int)(Math.random()*(50000+i));
            items.add(pos, numero);
        }

        Instant end2 = Instant.now();
        Duration dur2 = Duration.between(start2, end2);
        System.out.printf("ArrayList: The operation Add 50.000 random items in random positions. takes: %dms\n", dur2.toMillis());

        Instant start3 = Instant.now();
        // Some operation with ArrayList or LinkedList

        for(int i = 0; i < 100000; i++)
        {
            pos = (int)(Math.random()*(100000-i));
            items.remove(pos);
        }

        Instant end3 = Instant.now();
        Duration dur3 = Duration.between(start3, end3);
        System.out.printf("ArrayList: The operation Delete 50.000 items from random positions. takes: %dms\n", dur3.toMillis());
    }

}