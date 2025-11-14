package lamdaexample;

import java.util.*;

/**
 * Main program. It creates a list of Person objects and sorts it using different types of comparators
 */

public class Main {

    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Person("Nacho", 42));
        people.add(new Person("Juan", 70));
        people.add(new Person("Mario", 7));
        people.add(new Person("Laura", 4));
        people.add(new Person("Zaira", 38));
        people.add(new Person("Ana", 38));

        // Add here the code to sort list by name (ascending order), using PersonComparator class
        Collections.sort(people, new PersonComparator());

        System.out.println("People sorted by name (ASC), using PersonComparator");
        for (Person p: people)
            System.out.println(p);
        // Add here the code to sort list by age (descending) using an anonymous class

        Collections.sort(people, new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                return Integer.compare(o2.getAge(), o1.getAge());
            }
        });
        System.out.println("People sorted by age (descending), using anonymous");
        for (Person p: people)
            System.out.println(p);
        // Add here the code to sort list by age (ascending) using a lambda expression

            Collections.sort(people, (p1,p2) -> Integer.compare(p1.getAge(), p2.getAge()));
        System.out.println("People sorted by age (ascending), using lambda");
        for (Person p: people)
            System.out.println(p);

        //Bonus
        Comparator<Person> compAge = (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge());
        Comparator<Person> compName = (p1, p2) -> p1.getName().compareTo(p2.getName());

        Collections.sort(people, compAge.thenComparing(compName));

        System.out.println("People sorted by age and then by age");
        for (Person p: people)
            System.out.println(p);
    }
}
