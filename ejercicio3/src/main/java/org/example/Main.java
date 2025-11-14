package org.example;

import java.util.*;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Product> products = RellenarArray();

        Comparator<Product> comp = (p1, p2) ->
        {
            if(p1.getCategory().equals(p2.getCategory()))
                return p1.getName().compareTo(p2.getName());
            else {
                return 1;
            }
        }
        Collections.sort(products, comp);
        System.out.println("Productos ordenados por categoria y despues por nombre");
        for(Product p : products)
            System.out.println(p);

        List<Product> tablets = products.stream()
                .filter(p -> p.getCategory().equals("Tablets"))
                .collect(Collectors.toList());

        for(Product p : tablets)
            System.out.println(p);

        System.out.println("Ejercicio 3");

        OptionalDouble opt = products.stream()
                .filter(p ->p.getCategory().equals("Videogames"))
                .mapToDouble(p -> p.getPrice()).average();
        if(opt.isPresent())
            System.out.printf("Average: %2f\n", opt.getAsDouble());
        else System.out.println("No product matches");

        System.out.println("Ejercicio 4");

        BiFunction<List<Product>, Float, String> higher = (list, price) ->
        {
            return list.stream()
                    .filter(p ->p.getPrice() > price)
                    .map(p -> p.getName())
                    .collect(Collectors.joining("," ,"Products with price higher than" + price +";", ));
        };
        System.out.println(higher.apply(products, 100f));

        System.out.println("Ejercicio 5");
        
        Map<String, Long> productCount = products.stream()
                .collect(Collectors.groupingBy(p -> p.getCategory(), Collectors.));

        System.out.println(productCount);

    }
    public static List<Product> RellenarArray(){
        List<Product> products = new ArrayList<>();

        products.add(new Product("Assassin's Creed", "Videogames", 19.95f));
        products.add(new Product("MacBook Air 13\"", "Laptops", 1195));
        products.add(new Product("Lenovo Yoga 14\"", "Laptops", 549.95f));
        products.add(new Product("BQ Curie 8\"", "Tablets", 69.45f));
        products.add(new Product("Samsung Galaxy Tab 3 9.7\"", "Tablets", 210.25f));
        products.add(new Product("iPad Mini 3", "Tablets", 399.95f));
        products.add(new Product("Microsoft Surface 3", "Tablets", 419.75f));
        products.add(new Product("The Lasf of Us", "Videogames", 49.95f));
        products.add(new Product("Fifa 17", "Videogames", 69.95f));
        return products;
    }
}