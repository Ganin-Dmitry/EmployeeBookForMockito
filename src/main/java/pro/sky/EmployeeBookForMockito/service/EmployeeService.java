package pro.sky.EmployeeBookForMockito.service;

import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
    Employee addEmployee(String firstName,
                         String lastName,
                         Integer wage,
                         Integer department);

    Employee searchEmployee(String firstName,
                            String lastName);

    Employee removeEmployee(String firstName,
                            String lastName);

    String employeeMapToString();

    List<Employee> getEmployeesByDepartment(Integer id);

    Map<Integer, Employee> getEmployeeMap();
}
