package org.example;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student("Peter Pan", 23, Arrays.asList("Math","English","Programming","Philosophy")));
        list.add(new Student("Mary Lawson", 17, Arrays.asList("Physics","Spanish","Programming")));
        list.add(new Student("Sue Smith", 20, Arrays.asList("English","Literature","Philosophy")));
        list.add(new Student("John Peterson", 34, Arrays.asList("Math","Physics","Drawing","Chemistry")));
        list.add(new Student("Trevor Swanson", 19, Arrays.asList("English","Spanish","Drawing")));
        list.add(new Student("Jane Traviata", 15, Arrays.asList("Programming","Philosophy")));
        list.add(new Student("Boris Smirnoff", 26, Arrays.asList("Spanish","English","Music","Philosophy")));
        list.add(new Student("Laurent Garnier", 23, Arrays.asList("Math","Programming","Philosophy")));


        List<Student> older20 = filterStudents(list, st -> st.getAge() >= 20);
        System.out.println("Mayore de 20 años" + older20);


        List<Student> programming = filterStudents(list, st -> st.getSubjects().contains("Programming"));
        System.out.println("Que den programación"+ programming);


        List<Student> peter = filterStudents(list, st -> st.getName().contains("Peter"));
        System.out.println("Que contengan a peter" + peter);
    }

    public static List<Student> filterStudents(List<Student> srcList, Predicate<Student> predicate)
    {
       List<Student> destList = new ArrayList<>();

       for(Student st: srcList)
       {
           if(predicate.test(st))
               destList.add(st);
       }
       return destList;
    }
}