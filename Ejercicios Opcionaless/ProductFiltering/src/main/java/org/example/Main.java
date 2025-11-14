package org.example;

import java.text.DecimalFormat;
import java.text.Format;
import java.util.*;
import java.util.stream.Collectors;

//Program that get the data by using streams.
public class Main {
    public static void main(String[] args) {
        List<Product> products = RellenarProductos();

        //Filter the products to get those that belong to the electronics category.
        System.out.println("Electronics products:");
        ElectronicsCategory(products);
        System.out.println();

        //Calculate the total price of all products in the Furniture category
        System.out.println("Total price in Furniture category: ");
        TotalPriceFurniture(products);
        System.out.println();

        //Get a list of all unique categories from the product list.
        System.out.println("List of all the different categories");
        UniqueCategories(products);
        System.out.println();

        //Find the cheapest products in the "Clothing" category and display its name and price.
        System.out.println("Cheapest clothing product: ");
        CheapestClothing(products);
        System.out.println();

        //Group the products by category and print the number of product in each category
        System.out.println("Products by category: ");
        NumProductsCategory(products);
    }

    public static void NumProductsCategory(List<Product> products){
        Map<String, Long> number = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));

        number.forEach((key, value) ->
                System.out.println(key + " = " + value));
    }

    public static void CheapestClothing(List<Product> products) {
        DecimalFormat format = new DecimalFormat("#.00");
        products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("clothing"))
                .min(Comparator.comparingDouble(Product::getPrice))
                .ifPresent(p -> System.out.println("Name: "+ p.getName() + "\n\tPrice: "+ format.format(p.getPrice())
                + " €"));
    }

    public static void UniqueCategories(List<Product> products){
       List<String> categories = products.stream()
               .map(Product::getCategory)
               .distinct()
               .toList();

       for(String s: categories)
           System.out.println(s);

    }

    public static void TotalPriceFurniture(List<Product> products){
        DecimalFormat format = new DecimalFormat("#.00");
        //Utilizando Sum()
        Double totalPrice = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("furniture"))
                .mapToDouble(Product::getPrice).sum();

        //Usando reduse()
        /*
        Double sumPrice = products.stream()
             .filter(p -> p.getCategory().equalsIgnoreCase("furniture"))
             .mapToDouble(Product::getPrice)
             .reduce(0, (p,p1) -> p + p1);
        */
        System.out.println(format.format(totalPrice) + " €");
    }

    public static void ElectronicsCategory(List<Product> products){
        List<String> electronics = products.stream()
                .filter(p -> p.getCategory().equalsIgnoreCase("electronics"))
                .map(Product::getName)
                .toList();
        for(String s: electronics)
            System.out.println(s);
    }

    public static List<Product> RellenarProductos(){
        List<Product> products = new ArrayList<>();

        products.add(new Product("LG TV", "Electronics", 1199.99f));
        products.add(new Product("Sofa", "Furniture", 699.99f));
        products.add(new Product("Jeans", "Clothing", 29.99f));
        products.add(new Product("Play Station 5", "Electronics", 350f));
        products.add(new Product("Shorts", "Clothing", 25.99f));
        products.add(new Product("Chair", "Furniture", 35.99f));
        products.add(new Product("Logitech Mouse G305", "Electronics", 45.99f));
        products.add(new Product("Basic white shirt", "Clothing", 9.99f));
        products.add(new Product("Table", "Furniture", 544.99f));

        return products;
    }
}

//Diferencia entre collect.Collectors.toList y toList.  toList es inmutable, collect te permite agregar elementos