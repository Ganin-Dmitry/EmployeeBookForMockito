package pro.sky.EmployeeBookForMockito.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import pro.sky.EmployeeBookForMockito.exception.EmployeeAlreadyAddedException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeStorageIsFullException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private Map<Integer, Employee> employeeMap;
    private final Integer maxSize = 30;

    public EmployeeServiceImpl (Map<Integer, Employee> employeeMap) {
        this.employeeMap = employeeMap;
    }

    @PostConstruct
    public void setup () {
        this.employeeMap = new HashMap<>();
        System.out.println("Хранилище объектов создано");
    }

    @Override
    public Employee addEmployee(String firstName,
                                String lastName,
                                Integer wage,
                                Integer department) {
        if (department < 1 && department > 5) {
            throw new IllegalArgumentException("Не существует такого отдела");
        }
        if (!checkSizeStorage()) {
            throw new EmployeeStorageIsFullException();
        }
        Employee employee = new Employee(firstName, lastName, wage, department);
        if (checkEmployeeInStorage(employee)) {
            throw new EmployeeAlreadyAddedException();
        }
        employeeMap.put(employee.getId(), employee);
        return employee;
    }

    @Override
    public Employee searchEmployee(String firstName,
                                   String lastName) {
        Integer id = -1;
        for (Employee employee : employeeMap.values()) {
            if (firstName.equals(employee.getFirstName()) && lastName.equals(employee.getLastName())) {
                id = employee.getId();
            }
        }
        if (id == -1) {
            throw new EmployeeNotFoundException();
        }
        return employeeMap.get(id);
    }

    @Override
    public Employee removeEmployee(String firstName,
                                   String lastName) {
        Employee employee = searchEmployee(firstName, lastName);
        employeeMap.remove(employee.getId());
        return employee;
    }

    @Override
    public String employeeMapToString() {
        String fullMap = "";
        for (Employee employee : employeeMap.values()) {
            fullMap = fullMap + employee.toString();
        }
        return fullMap;
    }

    @Override
    public List<Employee> getEmployeesByDepartment(Integer id) {
        List<Employee> employeeList = new ArrayList<>();
        for (Employee employee : employeeMap.values()) {
            if (employee.getDepartment() == id) {
                employeeList.add(employee);
            }
        }
        return employeeList;
    }

    @Override
    public Map<Integer, Employee> getEmployeeMap() {
        return this.employeeMap;
    }

    private boolean checkEmployeeInStorage (Employee employee) {
        return employeeMap.containsValue(employee);
    }

    private boolean checkSizeStorage () {
        return employeeMap.size() > maxSize;
    }



}
