package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Book> libros = new ArrayList<>();
        libros.add(new Book("Alas de sangre", 25.9f));
        libros.add(new Book("Metamorfosis", 14.5f));
        libros.add(new Book("Orgullo y prejuicio", 19.5f));
        libros.add(new Book("Crimen y castigo", 19.5f));
        libros.add(new Book("Alas de hierro", 25.9f));
        libros.add(new Book("Alas de onix", 25.9f));
        libros.add(new Book("Tierra", 19.5f));

        Collections.sort(libros, (l1, l2) -> l1.getTitle().compareTo(l2.getTitle()));

        System.out.println("Libros ordenados por nombre");
        for(Book l : libros)
            System.out.println(l);

        Collections.sort(libros, (l1, l2) -> Float.compare(l2.getPrice(), l1.getPrice()));

        System.out.println("Libros ordenados por precio descendente");
        for(Book l : libros)
            System.out.println(l);
    }
}