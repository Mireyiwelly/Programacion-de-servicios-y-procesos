package org.example;

import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        List<Book> books = RellenarArray();

        //Sort the books by year of publication in ascending order and display their titles
        System.out.println("Sorted by year: ");
        SortedYear(books);
        System.out.println();

        //Filter the books to get those published after the year 2000 and print their titles and authors.
        System.out.println("Published after 2000: ");
        FilterByYear(books);
        System.out.println();

        //Find the most recently published book and display its title and year
        System.out.println("Most recently published book: ");
        RecentlyPublished(books);
        System.out.println();

        //Print the titles of all books written by a specific author
        System.out.println("Franz Kafka books");
        PublishedBook(books);
        System.out.println();

        //Group the author and print the number of books each author has written
        System.out.println("Books each author has written");
        BooksAuthor(books);
        System.out.println();
    }

    public static void RecentlyPublished(List<Book> books){
        books.stream()
                .max((b,b1) -> Integer.compare(b.getYear(), b1.getYear()))
                .ifPresent(b ->
                        System.out.println(b.getTitle() + " (" + b.getYear() + ")")
                );
    }

    public static void BooksAuthor(List<Book> books){
        Map<String, Long> title = books.stream()
                .collect(Collectors.groupingBy(Book::getAuthor, Collectors.counting()));

        title.forEach((key, value) ->
                System.out.println(key + " = " + value));
    }

    public static void PublishedBook(List<Book> books){
        List<Book> titles = books.stream()
                .filter(l -> l.getAuthor().equalsIgnoreCase("Franz Kafka"))
                .toList();
        for(Book b: titles)
            System.out.println(b.getTitle());
    }

    public static void FilterByYear(List<Book> books){
        List<Book> filter = books.stream()
                .filter(l -> l.getYear() > 2000)
                .toList();
        for(Book b : filter)
            System.out.println("Title: "+ b.getTitle()+ "\n\tAuthor: "+ b.getAuthor());
    }

    public static void SortedYear(List<Book> books){
        List<Book> sorted = books.stream()
                .sorted((b,b1) -> Integer.compare(b.getYear(), b1.getYear()))
                .toList();
        for(Book b : sorted)
            System.out.println("Title: " + b.getTitle() + "\n\tAuthor: "+ b.getAuthor());
    }

    public static List<Book> RellenarArray(){
      List<Book> books = new ArrayList<>();

      books.add(new Book("El proceso", "Franz Kafka", 1925));
      books.add(new Book("Crimen y castigo", "Fiódor Dostoyevski", 1866));
      books.add(new Book("Tierra", "Eloy Moreno", 2020));
      books.add(new Book("Cien años de soledad", "Gabriel García Márquez", 1967));
      books.add(new Book("1984", "George Orwell", 1949));
        books.add(new Book("Metamorfosis", "Franz Kafka", 1915));
      books.add(new Book("Rebelión en la granja", "George Orwell", 1945));

      return books;
    }
}