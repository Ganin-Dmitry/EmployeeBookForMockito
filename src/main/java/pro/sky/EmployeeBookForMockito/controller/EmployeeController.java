package pro.sky.EmployeeBookForMockito.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.EmployeeBookForMockito.model.Employee;
import pro.sky.EmployeeBookForMockito.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public Employee addEmployee (@RequestParam (required = false) String firstName,
                               @RequestParam (required = false) String lastName,
                               @RequestParam (required = false) Integer salary,
                               @RequestParam (required = false) Integer department) {
        return service.addEmployee(firstName, lastName, salary, department);
    }

    @GetMapping("/find")
    public Employee findEmployee (@RequestParam (required = false) String firstName,
                                @RequestParam (required = false) String lastName) {
        return service.searchEmployee(firstName, lastName);
    }

    @GetMapping("/remove")
    public Employee removeEmployee (@RequestParam (required = false) String firstName,
                                  @RequestParam (required = false) String lastName) {
        return service.removeEmployee(firstName, lastName);
    }

    @GetMapping("/print")
    public List<Employee> printEmployeeList () {
        return service.getEmployeeList();
    }

}
