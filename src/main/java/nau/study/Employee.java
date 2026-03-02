package nau.study;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
class Employee {
    private String fullName;
    private Integer age;
    private String department;
    private Double salary;

    @Override
    public String toString() {
        return String.format("%s, %d лет, Отдел: %s, З/П: %.2f", fullName, age, department, salary);
    }
}