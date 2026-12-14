package pro.sky.EmployeeBookForMockito.service;

import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.List;
import java.util.Map;

public interface DepartmentService {
    List<Employee> getListEmployeesByDepartment(Integer departmentId);
    Employee getMaxSalaryByDepartment(Integer departmentId);
    Employee getMinSalaryByDepartment(Integer departmentId);
    Integer getSumSalaryByDepartment(Integer departmentId);
    Map<Integer, List<Employee>> getAllEmployeesMap();
}
