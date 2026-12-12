package pro.sky.EmployeeBookForMockito.service;

import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.List;

public interface EmployeeService {
    Employee addEmployee(String firstName,
                         String lastName,
                         Integer wage,
                         Integer department);
    Employee searchEmployee(String firstName,
                            String lastName);
    Employee removeEmployee(String firstName,
                            String lastName);
    List<Employee> getEmployeeList();
}
