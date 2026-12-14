package pro.sky.EmployeeBookForMockito.service;

import org.springframework.stereotype.Service;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.IllegalDepartmentIdException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final EmployeeService employeeService;

    public DepartmentServiceImpl (EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public List<Employee> getListEmployeesByDepartment(Integer departmentId) {
        if (departmentId > 5 || departmentId < 1) {
            throw new IllegalDepartmentIdException();
        }
        return employeeService.getEmployeeList().stream()
                .filter(employee -> employee.getDepartment().equals(departmentId))
                .collect(Collectors.toList());
    }

    @Override
    public Employee getMaxSalaryByDepartment(Integer departmentId) {
        Optional<Employee> maxSalaryEmployee = getListEmployeesByDepartment(departmentId).stream()
                .max(Comparator.comparingInt(Employee :: getSalary));
        return maxSalaryEmployee.orElseThrow(EmployeeNotFoundException::new);
    }

    @Override
    public Employee getMinSalaryByDepartment(Integer departmentId) {
        Optional<Employee> maxSalaryEmployee = getListEmployeesByDepartment(departmentId).stream()
                .min(Comparator.comparingInt(Employee :: getSalary));
        return maxSalaryEmployee.orElseThrow(EmployeeNotFoundException::new);
    }

    @Override
    public Integer getSumSalaryByDepartment(Integer departmentId) {
        return getListEmployeesByDepartment(departmentId).stream()
                .mapToInt(Employee:: getSalary)
                .sum();
    }

    @Override
    public Map<Integer, List<Employee>> getAllEmployeesMap() {
        Map<Integer, List<Employee>> employeeMap = new HashMap<>();
        for (int i = 1; i < 6; i++) {
            employeeMap.put(i, getListEmployeesByDepartment(i));
        }
        return employeeMap;
    }

}
