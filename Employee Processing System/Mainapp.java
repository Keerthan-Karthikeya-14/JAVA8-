package Employee Processing System;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class Mainapp {

    public static void main(String[] args) {

        List<Employee> employee = Arrays.asList(
                new Employee(1,"john",70000,28,"IT"),
                new Employee(2,"sree",89000,32,"finance"),
                new Employee(3,"dimpu",90000,27,"HR"),
                new Employee(4,"kala",65000,36,"IT"),
                new Employee(5,"kittu",490000,23,"project manager"),
                new Employee(6,"ram",78000,20,"Manager"),
                new Employee(7,"harry",98000,28,"Admin"),
                new Employee(8,"demmi",100000,24,"developer"),
                new Employee(10,"cutti",150000,23,"developer")
        );

        Predicate<Employee> highSalary = e -> e.getSalary() > 5000;

        Function<Employee, String> formatter =
                e -> e.getName().toUpperCase() + " | " + e.getSalary() + " | " + e.getDepartment();

        Comparator<Employee> sortBySalary =
                Comparator.comparing(Employee::getSalary);

        Consumer<String> printer = System.out::println;

        Runnable task = () -> {

            System.out.println("---- Processing Started ----");

            List<String> result = employee.stream()
                    .filter(highSalary)
                    .sorted(sortBySalary)
                    .map(formatter)
                    .collect(Collectors.toList());

            result.forEach(printer);

            System.out.println("---- Processing Finished ----");
        };

        Thread t = new Thread(task);
        t.start();
    }
}