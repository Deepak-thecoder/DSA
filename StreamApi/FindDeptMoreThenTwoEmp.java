package StreamApi;

import Dto.Employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindDeptMoreThenTwoEmp {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", 25, 50000, "IT"),
                new Employee(2, "Bob", 30, 60000, "HR"),
                new Employee(3, "Charlie", 35, 75000, "IT"),
                new Employee(4, "David", 28, 55000, "Finance"),
                new Employee(5, "Emma", 40, 90000, "HR")
        );
        List<String> output = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() >= 2)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(output);
    }
}
