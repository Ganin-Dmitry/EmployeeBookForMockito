package pro.sky.EmployeeBookForMockito.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import pro.sky.EmployeeBookForMockito.exception.EmployeeAlreadyAddedException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeStorageIsFullException;
import pro.sky.EmployeeBookForMockito.exception.IllegalDepartmentIdException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.apache.commons.lang3.StringUtils.*;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static Integer maxSize = 10;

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
    public List<Employee> getEmployeeList()  {
        return employeeList;
    }

    @Override
    public Employee addEmployee(String firstName,
                                String lastName,
                                Integer salary,
                                Integer departmentId) {
        if (employeeList.size() > maxSize - 1) {
            throw new EmployeeStorageIsFullException();
        }
        if (departmentId < 1 || departmentId > 5) {
            throw new IllegalDepartmentIdException("Не существует такого отдела");
        }
        if (isBlank(firstName) || isBlank(lastName)) {
            throw new NullPointerException();
        }
        if (!(isAlpha(firstName) && isAlpha(lastName))) {
            throw new IllegalArgumentException("Запрещеные символы в имени");
        }
        firstName = capitalize(firstName.toLowerCase());
        lastName =  capitalize(lastName.toLowerCase());
        Employee employee = new Employee(firstName, lastName, salary, departmentId);
        if (employeeList.contains(employee)) {
            throw new EmployeeAlreadyAddedException();
        }
        employeeList.add(employee);
        return employee;
    }

    @Override
    public Employee searchEmployee(String firstName,
                                   String lastName) {
        String finalFirstName = capitalize(firstName.toLowerCase());
        String finalLastName = capitalize(lastName.toLowerCase());
        Optional<Employee> employee = employeeList.stream()
                .filter(e -> e.getFirstName().equals(finalFirstName) && e.getLastName().equals(finalLastName))
                .findFirst();
        return employee.orElseThrow(EmployeeNotFoundException::new);
    }

    @Override
    public Employee removeEmployee(String firstName,
                                   String lastName) {
        String finalFirstName = capitalize(firstName.toLowerCase());
        String finalLastName = capitalize(lastName.toLowerCase());
        Employee employee = searchEmployee(finalFirstName, finalLastName);
        employeeList.remove(employee);
        return employee;
    }

}
