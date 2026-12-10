package pro.sky.EmployeeBookForMockito.model;

import java.util.Objects;

public class Employee {

    private Integer countId = 0;

    private String firstName;
    private String lastName;
    private Integer wage;
    private Integer department;
    private Integer id;

    public Employee(String firstName, String lastName, Integer wage, Integer department) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.wage = wage;
        this.department = department;
        this.id = countId;
        countId++;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Integer getWage() {
        return wage;
    }

    public void setWage(Integer wage) {
        this.wage = wage;
    }

    public Integer getDepartment() {
        return department;
    }

    public void setDepartment(Integer department) {
        this.department = department;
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
        return Objects.hash(countId, firstName, lastName, wage, department, id);
    }

    @Override
    public String toString() {
        return "========================================\n" +
                "ID: " + this.getId() + "\n" +
                "Имя: " + this.getFirstName() + " " + this.getLastName() + "\n" +
                "ЗП: " + this.getWage() + "\n" +
                "Отдел: " + getValueById(this.id) + "\n" +
                "========================================\n";
    }
}
