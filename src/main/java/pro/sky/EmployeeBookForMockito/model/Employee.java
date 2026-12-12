package pro.sky.EmployeeBookForMockito.model;

import java.util.Objects;

public class Employee {

    private final String firstName;
    private final String lastName;
    private Integer salary;
    private final String department;
    private final Integer id;

    private Integer countId = 1;

    public Employee(String firstName,
                    String lastName,
                    Integer salary,
                    Integer departmentId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.department = getValueById(departmentId);
        this.id = countId;
        countId++;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getSalary() {
        return salary;
    }

    public void setSalary(Integer salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getId() {
        return id;
    }

    public static String getValueById(Integer id) {
        return switch (id) {
            case 1 -> "Управление";
            case 2 -> "HR";
            case 3 -> "Разработка";
            case 4 -> "Тестировка";
            case 5 -> "Системное администрирование";
            default -> "Error";
        };
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(firstName, employee.firstName) && Objects.equals(lastName, employee.lastName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, salary, department);
    }

    @Override
    public String toString() {
        return "========================================\n" +
                "ID: " + this.getId() + "\n" +
                "Имя: " + this.getFirstName() + " " + this.getLastName() + "\n" +
                "ЗП: " + this.getSalary() + "\n" +
                "Отдел: " + this.getDepartment() + "\n" +
                "========================================\n";
    }

}
