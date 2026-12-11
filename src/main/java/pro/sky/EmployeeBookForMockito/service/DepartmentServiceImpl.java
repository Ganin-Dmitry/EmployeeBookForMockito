package pro.sky.EmployeeBookForMockito.service;

import pro.sky.EmployeeBookForMockito.model.Employee;

public class DepartmentServiceImpl implements DepartmentService {
    private final EmployeeService employeeService;

    public DepartmentServiceImpl (EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public String getListEmployeesByDepartment(Integer id) {
        String listEmployees = "";
        for (Employee employee : employeeService.getEmployeesByDepartment(id)) {
            listEmployees = listEmployees + employee.toString();
        }
        return listEmployees;
    }

    @Override
    public Integer getMaxSalaryByDepartment(Integer id) {
        Integer maxSalary = 0;
        for (Employee employee : employeeService.getEmployeesByDepartment(id)) {
            if (employee.getWage() > maxSalary) {
                maxSalary = employee.getWage();
            }
        }
        return maxSalary;
    }

    @Override
    public Integer getMinSalaryByDepartment(Integer id) {
        Integer minSalary = 2147483647;
        for (Employee employee : employeeService.getEmployeesByDepartment(id)) {
            if (employee.getWage() < minSalary) {
                minSalary = employee.getWage();
            }
        }
        return minSalary;
    }

    @Override
    public Integer getSumSalaryByDepartment(Integer id) {
        Integer sumSalary = 0;
        for (Employee employee : employeeService.getEmployeesByDepartment(id)) {
            sumSalary += employee.getWage();
        }
        return sumSalary;
    }

    @Override
    public String getListAllEmployeesByDepartment() {
        return "Работники отдела управления:\n" + getListEmployeesByDepartment(1) + "\n" +
                "Работники отдела HR:\n" + getListEmployeesByDepartment(2) + "\n" +
                "Работник отдела разработки:\n" + getListEmployeesByDepartment(3) + "\n" +
                "Работники отдела тестировки:\n" + getListEmployeesByDepartment(4) + "\n" +
                "Работники отдела системного администрирования:\n" + getListEmployeesByDepartment(5);
    }
}
