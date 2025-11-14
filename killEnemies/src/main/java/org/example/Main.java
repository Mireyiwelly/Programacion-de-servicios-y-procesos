package org.example;

import java.util.ArrayList;
import java.util.Collections;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<Character> personajes = new ArrayList<>(10);
        personajes.add(new Friend());
        personajes.add(new Friend());
        personajes.add(new Friend());
        personajes.add(new Friend());
        personajes.add(new Friend());
        personajes.add(new Enemy());
        personajes.add(new Enemy());
        personajes.add(new Enemy());
        personajes.add(new Enemy());
        personajes.add(new Enemy());

        Collections.shuffle(personajes);

        int cont= 0;
        for( Character c:personajes)
        {
            if(c.isEnemy())
                System.out.println("Character"+ cont+"is an enemy! kill it!");
            cont++;
        }
    }
}