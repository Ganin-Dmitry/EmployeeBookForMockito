package pro.sky.EmployeeBookForMockito.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pro.sky.EmployeeBookForMockito.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController (DepartmentService service) {
        this.service = service;
    }

    @GetMapping("/{id}/employees")
    public String printListByDepartment (@PathVariable Integer id) {
        return service.getListEmployeesByDepartment(id);
    }

    @GetMapping("/{id}/salary/sum")
    public String getSumSalaryByDepartment (@PathVariable Integer id) {
        return service.getSumSalaryByDepartment(id).toString();
    }

    @GetMapping("/{id}/salary/max")
    public String getMaxSalaryByDepartment (@PathVariable Integer id) {
        return service.getMaxSalaryByDepartment(id).toString();
    }

    @GetMapping("/{id}/salary/min")
    public String getMinSalaryByDepartment (@PathVariable Integer id) {
        return service.getMinSalaryByDepartment(id).toString();
    }

    @GetMapping("/employees")
    public String printListAllEmployeesByDepartment () {
        return service.getListAllEmployeesByDepartment();
    }
}
