package nau.study;

import java.util.ArrayList;
import java.util.List;

public class Task3 {
    public static void main(String[] args) {
        List<Employee> list = new ArrayList<>();
        list.add(new Employee("Иванов И.И.", 35, "IT", 120000.0));
        list.add(new Employee("Петров П.П", 28, "HR", 70000.0));
        list.add(new Employee("Сидоров С.С.", 42, "IT", 150000.0));
        list.add(new Employee("Смирнова А.А.", 25, "Sales", 90000.0));
        list.add(new Employee("Кузнецова К.К.", 30, "IT", 110000.0));

        String department = "IT";

        double averageSalary = list.stream()
                .filter(e -> e.getDepartment().equals(department))
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        System.out.println(averageSalary);
    }
}