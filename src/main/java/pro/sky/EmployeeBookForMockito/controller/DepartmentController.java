package pro.sky.EmployeeBookForMockito.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.EmployeeBookForMockito.model.Employee;
import pro.sky.EmployeeBookForMockito.service.DepartmentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController (DepartmentService service) {
        this.service = service;
    }

    @GetMapping("/{id}/employees")
    public List<Employee> getEmployeesInDepartment (@PathVariable Integer id) {
        return service.getListEmployeesByDepartment(id);
    }

    @GetMapping("/{id}/salary/sum")
    public Integer getSumSalary (@PathVariable Integer id) {
        return service.getSumSalaryByDepartment(id);
    }

    @GetMapping("/{id}/salary/max")
    public Employee getMaxSalary (@PathVariable Integer id) {
        return service.getMaxSalaryByDepartment(id);
    }

    @GetMapping("/{id}/salary/min")
    public Employee getMinSalary (@PathVariable Integer id) {
        return service.getMinSalaryByDepartment(id);
    }

    @GetMapping("/employees")
    public Map<Integer, List<Employee>> getAllEmployeesByDepartments () {
        return service.getAllEmployeesMap();
    }

}
