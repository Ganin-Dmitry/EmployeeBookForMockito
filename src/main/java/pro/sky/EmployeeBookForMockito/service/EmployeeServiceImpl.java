package pro.sky.EmployeeBookForMockito.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import pro.sky.EmployeeBookForMockito.exception.EmployeeAlreadyAddedException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeStorageIsFullException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.apache.commons.lang3.StringUtils.*;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private List<Employee> employeeList;

    public EmployeeServiceImpl (List<Employee> employeeMap) {
        this.employeeList = employeeMap;
    }

    @PostConstruct
    public void setup () {
        this.employeeList = new ArrayList<>();
        System.out.println("Хранилище объектов создано");
    }

    @Override
    public List<Employee> getEmployeeList() {
        return employeeList;
    }

    @Override
    public Employee addEmployee(String firstName,
                                String lastName,
                                Integer wage,
                                Integer departmentId) {
        if (departmentId < 1 && departmentId > 5) {
            throw new IllegalArgumentException("Не существует такого отдела");
        }
        if (isAlphaSpace(firstName) && isAlphaSpace(lastName)) {
            throw new IllegalArgumentException("Запрещеные символы в имени");
        }
        if (employeeList.size() > 10) {
            throw new EmployeeStorageIsFullException();
        }
        firstName = capitalize(firstName.toLowerCase().trim());
        lastName =  capitalize(lastName.toLowerCase().trim());
        Employee employee = new Employee(firstName, lastName, wage, departmentId);
        if (employeeList.contains(employee)) {
            throw new EmployeeAlreadyAddedException();
        }
        employeeList.add(employee);
        return employee;
    }

    @Override
    public Employee searchEmployee(String firstName,
                                   String lastName) {
        String finalFirstName = capitalize(firstName.toLowerCase().trim());
        String finalLastName = capitalize(lastName.toLowerCase().trim());
        Optional<Employee> employee = employeeList.stream()
                .filter(e -> e.getFirstName().equals(finalFirstName) && e.getLastName().equals(finalLastName))
                .findFirst();
        return employee.orElseThrow(EmployeeNotFoundException::new);
    }

    @Override
    public Employee removeEmployee(String firstName,
                                   String lastName) {
        String finalFirstName = capitalize(firstName.toLowerCase().trim());
        String finalLastName = capitalize(lastName.toLowerCase().trim());
        Employee employee = searchEmployee(finalFirstName, finalLastName);
        employeeList.remove(employee);
        return employee;
    }

}
