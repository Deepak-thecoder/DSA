package StreamApi;

import Dto.Employee;

import java.util.List;

public class AvgAgeOfEmployee {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", 25, 50000, "IT"),
                new Employee(2, "Bob", 30, 60000, "HR"),
                new Employee(3, "Charlie", 35, 75000, "IT"),
                new Employee(4, "David", 28, 55000, "Finance"),
                new Employee(5, "Emma", 40, 90000, "HR")
        );
        Double output = employees.stream()
                .mapToInt(Employee::getAge).average().orElse(0.0);
        System.out.println(output);
    }
}
