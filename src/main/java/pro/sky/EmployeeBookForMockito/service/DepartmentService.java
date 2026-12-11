package pro.sky.EmployeeBookForMockito.service;

public interface DepartmentService {
    String getListEmployeesByDepartment(Integer id);

    Integer getMaxSalaryByDepartment(Integer id);

    Integer getMinSalaryByDepartment(Integer id);

    Integer getSumSalaryByDepartment(Integer id);

    String getListAllEmployeesByDepartment();
}
