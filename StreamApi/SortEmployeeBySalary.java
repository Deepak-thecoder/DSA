package StreamApi;

import Dto.Employee;

import java.util.Comparator;
import java.util.List;

public class SortEmployeeBySalary {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", 25, 50000, "IT"),
                new Employee(2, "Bob", 30, 60000, "HR"),
                new Employee(3, "Charlie", 35, 75000, "IT"),
                new Employee(4, "David", 28, 55000, "Finance"),
                new Employee(5, "Emma", 40, 90000, "HR")
        );
        List<Employee> ascendingOrder = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
        System.out.println(ascendingOrder);

        List<Employee> descendingOrder = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .toList();
        System.out.println(descendingOrder);
    }
}
