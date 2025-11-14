package org.example;

import java.util.*;
import java.util.stream.Collectors;


public class Main {
    public static void main(String[] args) {
        List<Student> students = RellenarEstudiantes();

        //Sort the students by age in descending order and diplay their names.
        System.out.println("Descending order: ");
        DescendingOrder(students);
        System.out.println();

        //Calculate the average grade of all students and print the result
        System.out.println("Avarege grade: ");
        AverageGrade(students);
        System.out.println();

        //Find the student with the highest average grade and display their name
        System.out.println("Student with average grade:");
        HighestAverage(students);
        System.out.println();

        //Print the names of students who are older than 20.
        System.out.println("Older than 20:");
        StudentsName(students);
        System.out.println();

        //Create a map where the key is the student's name and the value is their average grade.
        System.out.println("Map with students info: ");
        MapStudents(students);
    }

    public static void HighestAverage(List<Student> students){

    }

    public static void MapStudents(List<Student> students){

    }

    public static void StudentsName(List<Student> students){
        List<String> names = students.stream()
                .filter(s -> s.getAge() > 20)
                .map(Student::getName)
                .toList();

        for(String s: names)
            System.out.println(s);
    }

    public static void AverageGrade(List<Student> students){
        OptionalDouble avg = students.stream()
                .flatMap(s -> s.getGrades().stream())
                .mapToInt(Integer::intValue)
                .average();

        System.out.println("Average: " + (avg.isPresent() ? avg.getAsDouble() : 0));
    }

    public static void DescendingOrder(List<Student> students){
        List<String> names = students.stream()
                .sorted((s1,s2) -> Integer.compare(s2.getAge(), s1.getAge()))
                .map(Student::getName)
                .toList();

        for(String s: names)
            System.out.println(s);
    }

    public static List<Student> RellenarEstudiantes(){
        List<Student> students = new ArrayList<>();

        students.add(new Student("Borja", 17, Arrays.asList(7,8,6,3,9)));
        students.add(new Student("Santi", 20, Arrays.asList(9,8,7,10,9)));
        students.add(new Student("Jorge", 19, Arrays.asList(6,5,8,7,8)));
        students.add(new Student("Jordi", 21, Arrays.asList(4,8,10,6,7)));
        students.add(new Student("Paula", 23, Arrays.asList(2,5,9,6,6)));

        return students;
    }
}