
package day03_18_11;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | " + salary;
    }
}

public class EmployeeStreamOperations {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(101, "Ravi", "IT", 60000),
                new Employee(102, "Priya", "HR", 45000),
                new Employee(103, "Arjun", "IT", 75000),
                new Employee(104, "Sneha", "Finance", 55000),
                new Employee(105, "Kiran", "HR", 40000)
        );


        employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .forEach(System.out::println);


        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);


        employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .forEach(System.out::println);


        employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .forEach(System.out::println);


        employees.stream()
                .filter(e -> e.getSalary() > 40000)
                .peek(e -> System.out.println("Filtered: " + e.getName()))
                .map(Employee::getName)
                .forEach(System.out::println);


        employees.stream()
                .skip(2)
                .forEach(System.out::println);


        double totalSalary = employees.stream()
                .map(Employee::getSalary)
                .reduce(0.0, Double::sum);

        System.out.println("Total Salary: " + totalSalary);


        boolean allAbove30000 = employees.stream()
                .allMatch(e -> e.getSalary() > 30000);

        System.out.println("All above 30000: " + allAbove30000);


        boolean anyAbove70000 = employees.stream()
                .anyMatch(e -> e.getSalary() > 70000);

        System.out.println("Any above 70000: " + anyAbove70000);


        boolean noneBelow30000 = employees.stream()
                .noneMatch(e -> e.getSalary() < 30000);

        System.out.println("None below 30000: " + noneBelow30000);


        Optional<Employee> anyEmployee = employees.stream()
                .findAny();

        anyEmployee.ifPresent(System.out::println);


        Object[] employeeArray = employees.stream()
                .toArray();

        System.out.println("Array size: " + employeeArray.length);


        long count = employees.stream().count();

        System.out.println("Employee Count: " + count);


        employees.stream()
                .forEach(System.out::println);


        Map<String, List<Employee>> groupedEmployees =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println("Grouped by Department: " + groupedEmployees);


        Map<Boolean, List<Employee>> partitionedEmployees =
                employees.stream()
                        .collect(Collectors.partitioningBy(
                                e -> e.getSalary() > 50000
                        ));

        System.out.println("Salary above 50000: " + partitionedEmployees);


        Optional<String> name = Optional.of("Ravi");

        System.out.println(name.get());


        String employeeName = null;
        Optional<String> nullableName = Optional.ofNullable(employeeName);

        System.out.println(nullableName.orElse("No Name Found"));


        Optional<String> emptyValue = Optional.empty();

        System.out.println(emptyValue.orElse("Value is Empty"));
    }
}
