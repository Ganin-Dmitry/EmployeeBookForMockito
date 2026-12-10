package pro.sky.EmployeeBookForMockito.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.EmployeeBookForMockito.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/add")
    public String addEmployee (@RequestParam (required = false) String firstName,
                               @RequestParam (required = false) String lastName,
                               @RequestParam (required = false) Integer wage,
                               @RequestParam (required = false) Integer department) {
        return service.addEmployee(firstName, lastName, wage, department).toString();
    }

    @GetMapping("/find")
    public String findEmployee (@RequestParam (required = false) String firstName,
                                @RequestParam (required = false) String lastName) {
        return service.searchEmployee(firstName, lastName).toString();
    }

    @GetMapping("/remove")
    public String removeEmployee (@RequestParam (required = false) String firstName,
                                  @RequestParam (required = false) String lastName) {
        return service.removeEmployee(firstName, lastName).toString();
    }

    @GetMapping("/print")
    public String printEmployeeList () {
        return service.employeeMapToString();
    }

}
