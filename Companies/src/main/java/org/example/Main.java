package org.example;

import java.awt.*;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TreeMap<Company, TreeSet<Person>> mapa = new TreeMap<>();

        // Empresa 1
        Company e1 = new Company("TechCorp", 50000);
        TreeSet<Person> personas1 = new TreeSet<>();
        personas1.add(new Person("Ana", 30));
        personas1.add(new Person("Luis", 25));
        personas1.add(new Person("Marta", 40));
        mapa.put(e1, personas1);

        // Empresa 2
        Company e2 = new Company("FinanzasPro", 75000);
        TreeSet<Person> personas2 = new TreeSet<>();
        personas2.add(new Person("Carlos", 45));
        personas2.add(new Person("Sofía", 28));
        personas2.add(new Person("Pedro", 35));
        mapa.put(e2, personas2);

        // Empresa 3
        Company e3 = new Company("ConstruccionesSA", 30000);
        TreeSet<Person> personas3 = new TreeSet<>();
        personas3.add(new Person("Diego", 50));
        personas3.add(new Person("Lucía", 22));
        personas3.add(new Person("Raúl", 33));
        mapa.put(e3, personas3);

        // Iterar con entrySet()
        for (Map.Entry<Company, TreeSet<Person>> entry : mapa.entrySet()) {
            Company empresa = entry.getKey();
            TreeSet<Person> personas = entry.getValue();

            System.out.println(empresa);
            for (Person p : personas) {
                System.out.println("   - " + p);
            }

        }
    }
}