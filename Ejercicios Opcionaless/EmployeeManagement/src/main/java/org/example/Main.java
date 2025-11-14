package org.example;

import java.text.DecimalFormat;
import java.util.*;
import java.util.stream.Collectors;

//Program that use streams for get information of a class

public class Main {
    public static void main(String[] args) {
        List<Employee> empleados = RellenarLista();

        System.out.println("Ordered by ascendent price");
        OrdenadoDineroAsc(empleados);
        System.out.println();

        System.out.println("Greater than 50000€");
        GreaterThan(empleados);
        System.out.println();

        System.out.println("Highest Salary: ");
        MaxSalary(empleados);
        System.out.println();

        System.out.println("Engineering Employees: ");
        EngineeringEmployees(empleados);
        System.out.println();

        System.out.println("Average salary on marketing department: ");
        AverageSalary(empleados);

    }

    public static void AverageSalary(List<Employee> empleados){
        DecimalFormat format = new DecimalFormat("#.00");

        OptionalDouble average = empleados.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("marketing"))
                .mapToDouble(Employee::getSalary).average();

        System.out.println(average.isPresent()?"Avg: " + format.format(average.getAsDouble())+ " €":"No salary data");
    }

    public static void EngineeringEmployees(List<Employee> empleados){
        String Engineering = empleados.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("engineering"))
                .map(Employee::getName)
                .collect(Collectors.joining(", "));

        System.out.println(Engineering);
    }

    public static void OrdenadoDineroAsc(List<Employee> empleados){
        //Ordenar los empleados por el salario en orden ascendente usuando una expresióin lambda.
          List<Employee> ordenados = empleados.stream()
                .sorted((e,e1) -> Double.compare(e.getSalary(), e1.getSalary()))
                  .toList();
        for(Employee e : ordenados)
            System.out.println(e);

        //Otra forma de hacer el sorted que me ha recomendado intelj
        //Comparator.comparingDouble(Employee::getSalary)
    }


    public static void MaxSalary(List<Employee> empleados){
        //El salario más alto de todos
        Optional<String> max = empleados.stream()
                .sorted((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()))
                .map(Employee::getName)
                .findFirst();

        System.out.println(max.isPresent()?"Máx salary: " + max.get() :"No salary data");


    }

    public static void GreaterThan(List<Employee> empleados){
        // Empleados con sueldo mayor a 50000.
        List<Employee> sueldo = empleados.stream()
                .filter(e -> e.getSalary() > 50000f)
                .toList();
        for(Employee e : sueldo)
            System.out.println(e);
    }

    public static List<Employee> RellenarLista(){
        List<Employee> empleados = new ArrayList<>();
        empleados.add(new Employee("Borja", "Desarrollador Junior", 30500f));
        empleados.add(new Employee("Santi", "Engineering", 70000f));
        empleados.add(new Employee("Jorge", "Infraestructura", 62000f));
        empleados.add(new Employee("Jordi", "Soporte técnico", 41500f));
        empleados.add(new Employee("Amanda", "Marketing", 25000f));
        empleados.add(new Employee("Paula", "Engineering", 82500f));
        empleados.add(new Employee("María", "Marketing", 26500f));
        empleados.add(new Employee("Juan", "Marketing", 25520f));

        return empleados;
    }
}