package pro.sky.EmployeeBookForMockito.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import pro.sky.EmployeeBookForMockito.exception.EmployeeAlreadyAddedException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.EmployeeStorageIsFullException;
import pro.sky.EmployeeBookForMockito.exception.IllegalDepartmentIdException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.ArrayList;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static pro.sky.EmployeeBookForMockito.constants.EmployeeBookConstants.*;

public class EmployeeServiceTest {

    private EmployeeService out;

    @BeforeEach
    public void initService () {
        out = new EmployeeServiceImpl(new ArrayList<>());
    }

    @Test
    public void shouldCapitalizeNameAndAddEmployeeInList () {
        Employee employee1 = new Employee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);
        Employee employee2 = out.addEmployee(RANDOM_CASE_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);

        assertEquals(employee1, employee2);
        assertEquals(1, out.getEmployeeList().size());
    }

    @Test
    public void shouldTrowExceptionByFullStorage () {
        fillStorage();
        assertThrows(EmployeeStorageIsFullException.class,
                () -> out.addEmployee(
                        DEFAULT_FIRST_NAME,
                        DEFAULT_LAST_NAME,
                        DEFAULT_SALARY,
                        DEFAULT_DEPARTMENT_ID));
    }

    @ParameterizedTest
    @MethodSource("setArgumentsForThrowTest")
    public void shouldTrowException (String firstName, Integer departmentId, Class<?extends RuntimeException> e) {
        assertThrows(e, () -> out.addEmployee(
                firstName,
                DEFAULT_LAST_NAME,
                DEFAULT_SALARY,
                departmentId));
    }

    @Test
    public void shouldTrowExceptionIfEmployeeAlreadyAdd () {
        out.addEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);
        assertThrows(EmployeeAlreadyAddedException.class,
                () -> out.addEmployee(
                        DEFAULT_FIRST_NAME,
                        DEFAULT_LAST_NAME,
                        TWO_SALARY,
                        TWO_DEPARTMENT_ID));
        assertThrows(EmployeeAlreadyAddedException.class,
                () -> out.addEmployee(
                        DEFAULT_FIRST_NAME,
                        DEFAULT_LAST_NAME,
                        DEFAULT_SALARY,
                        DEFAULT_DEPARTMENT_ID));
    }

    @Test
    public void shouldCapitalizeNameAndFindEmployeeByNameOrTrowException () {
        Employee employee1 = out.addEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);
        Employee employee2 = out.searchEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME);
        Employee employee3 = out.searchEmployee(RANDOM_CASE_NAME, DEFAULT_LAST_NAME);

        assertEquals(employee1, employee2);
        assertEquals(employee1, employee3);
        assertThrows(EmployeeNotFoundException.class,
                () -> out.searchEmployee(TWO_FIRST_NAME, TWO_LAST_NAME));
    }

    @Test
    public void shouldCapitalizeNameAndRemoveEmployeeByNameOrTrowException () {
        Employee employee1 = out.addEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);

        assertDoesNotThrow(() -> out.searchEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME));

        Employee employee2 = out.removeEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME);
        out.addEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);

        assertDoesNotThrow(() -> out.removeEmployee(RANDOM_CASE_NAME, DEFAULT_LAST_NAME));
        assertEquals(employee1, employee2);
        assertThrows(EmployeeNotFoundException.class,
                () -> out.removeEmployee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME));
    }

    public void fillStorage () {
        for (Employee employee : FULL_EMPLOYEE_LIST) {
            out.addEmployee(
                    employee.getFirstName(),
                    employee.getLastName(),
                    employee.getSalary(),
                    employee.getDepartment());
        }
    }

    public static Stream<Arguments> setArgumentsForThrowTest () {
        return Stream.of(
                Arguments.of(DEFAULT_FIRST_NAME, GREAT_DEPARTMENT_ID, IllegalDepartmentIdException.class),
                Arguments.of(DEFAULT_FIRST_NAME, LESS_DEPARTMENT_ID, IllegalDepartmentIdException.class),
                Arguments.of(EMPTY_NAME, DEFAULT_DEPARTMENT_ID, NullPointerException.class),
                Arguments.of(null, DEFAULT_DEPARTMENT_ID, NullPointerException.class),
                Arguments.of(ILLEGAL_NAME, DEFAULT_DEPARTMENT_ID, IllegalArgumentException.class)
        );
    }
}
