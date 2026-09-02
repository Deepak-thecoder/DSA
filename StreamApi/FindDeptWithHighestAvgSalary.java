package StreamApi;

import Dto.Employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindDeptWithHighestAvgSalary {
    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee(1, "Alice", 25, 50000, "IT"),
                new Employee(2, "Bob", 30, 60000, "HR"),
                new Employee(3, "Charlie", 35, 75000, "IT"),
                new Employee(4, "David", 28, 55000, "Finance"),
                new Employee(5, "Emma", 40, 90000, "HR")
        );
        Map.Entry<String, Double> output = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);
        System.out.println(output);
    }
}
