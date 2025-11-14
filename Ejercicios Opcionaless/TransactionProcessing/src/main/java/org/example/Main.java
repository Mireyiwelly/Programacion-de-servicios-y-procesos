package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Transaction> transactions = RellenarTransacciones();

        //Filter the transactions to get those of type "Credit" and print their IDs and amounts
        System.out.println("Filter by Credit: ");
        FilterCredit(transactions);
        System.out.println();

        //Calculate the amount of "Debit" transactions
        System.out.println("Total amount of Debit: ");
        AmountDebit(transactions);
        System.out.println();

        //Find the transaction with the highest amount and display its ID and type
        System.out.println("The transaction with highest amount: ");
        HighestAmount(transactions);
        System.out.println();

        //Print the IDs of all transactions with an amount greater than 500€
        System.out.println("Amount greater than 500€: ");
        GreaterThan(transactions);
        System.out.println();

        //Group the transactions by type and print total amount for each type
        System.out.println("Grouping by type: ");
        GroupingBy(transactions);

    }

    public static void GroupingBy(List<Transaction> transactions){
        Map<String, Double> grouping = transactions.stream()
                .collect(Collectors.groupingBy(Transaction::getType,
                        Collectors.summingDouble(Transaction::getAmount)
                ));
        grouping.forEach((key, value) ->
                System.out.println(key + " = " + value + "€"));
    }


    public static void GreaterThan(List<Transaction> transactions){
        List<Integer> ids = transactions.stream()
                .filter(t -> t.getAmount() > 500)
                .map(Transaction::getId)
                .toList();

        for(Integer i: ids)
            System.out.println(i);
    }

    public static void HighestAmount(List<Transaction> transactions){
        transactions.stream()
                .max(Comparator.comparingDouble(Transaction::getAmount))
                .ifPresent(t -> System.out.println("ID: "+ t.getId()+ " \n\tType:"+ t.getType()));
    }

    public static void AmountDebit(List<Transaction> transactions){
        Optional<Double> total = transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("debit"))
                .map(Transaction::getAmount)
                .reduce(Double::sum);

        System.out.println(total.isPresent()? total.get() + " €": "No data");
    }

    public static void FilterCredit(List<Transaction> transactions){
        List<Integer> ids= transactions.stream()
                .filter(t -> t.getType().equalsIgnoreCase("credit"))
                .map(Transaction::getId)
                .toList();

        for(Integer i: ids)
            System.out.println(i);
    }

    public static List<Transaction> RellenarTransacciones(){
        List<Transaction> transactions = new ArrayList<>();

        transactions.add(new Transaction(1, "Credit", 1200));
        transactions.add(new Transaction(2, "Debit", 1000));
        transactions.add(new Transaction(3, "Credit", 120));
        transactions.add(new Transaction(4, "Credit", 345));
        transactions.add(new Transaction(5, "Debit", 38));
        transactions.add(new Transaction(6, "Credit", 698));
        transactions.add(new Transaction(7, "Debit", 295));
        transactions.add(new Transaction(8, "Debit", 925));
        transactions.add(new Transaction(9, "Credit", 281));
        transactions.add(new Transaction(10, "Debit", 931));

        return  transactions;
    }
}