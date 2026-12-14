package pro.sky.EmployeeBookForMockito.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.EmployeeBookForMockito.exception.EmployeeNotFoundException;
import pro.sky.EmployeeBookForMockito.exception.IllegalDepartmentIdException;
import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static pro.sky.EmployeeBookForMockito.constants.EmployeeBookConstants.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

    @Mock
    private EmployeeService serviceMock;

    @InjectMocks
    private DepartmentServiceImpl out;

    @ParameterizedTest
    @MethodSource("setArgumentsForMethodGetListEmployeeByDepartment")
    public void shouldReturnEmployeeListByDepartmentOrThrowException (
            List<Employee> fillList,
            Integer departmentID,
            List<Employee> employeeList) {
        when(serviceMock.getEmployeeList()).thenReturn(fillList);

        assertIterableEquals(out.getListEmployeesByDepartment(departmentID), employeeList);
    }

    @Test
    public void shouldThrowExceptionByIllegalDepartmentId () {
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getListEmployeesByDepartment(GREAT_DEPARTMENT_ID));
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getListEmployeesByDepartment(LESS_DEPARTMENT_ID));
    }

    @ParameterizedTest
    @MethodSource("setArgumentsForMethodMaxSalary")
    public void shouldReturnMaxSalaryByDepartment (
            Integer departmentId,
            Integer maxSalary) {
        when(serviceMock.getEmployeeList()).thenReturn(FULL_EMPLOYEE_LIST);

        assertEquals(out.getMaxSalaryByDepartment(departmentId).getSalary(), maxSalary);
    }

    @Test
    public void shouldThrowExceptionIfIllegalDepartmentIdOrNotFoundDepartmentInMaxMethod () {
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getMaxSalaryByDepartment(LESS_DEPARTMENT_ID));
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getMaxSalaryByDepartment(GREAT_DEPARTMENT_ID));

        when(serviceMock.getEmployeeList()).thenReturn(DEFAULT_EMPLOYEE_LIST);

        assertThrows(EmployeeNotFoundException.class,
                () -> out.getMaxSalaryByDepartment(5));
    }

    @ParameterizedTest
    @MethodSource("setArgumentsForMethodMinSalary")
    public void shouldReturnMinSalaryByDepartment (
            Integer departmentId,
            Integer minSalary) {
        when(serviceMock.getEmployeeList()).thenReturn(FULL_EMPLOYEE_LIST);

        assertEquals(out.getMinSalaryByDepartment(departmentId).getSalary(), minSalary);
    }

    @Test
    public void shouldThrowExceptionIfIllegalDepartmentIdOrNotFoundDepartmentInMinMethod () {
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getMinSalaryByDepartment(LESS_DEPARTMENT_ID));
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getMinSalaryByDepartment(GREAT_DEPARTMENT_ID));

        when(serviceMock.getEmployeeList()).thenReturn(DEFAULT_EMPLOYEE_LIST);

        assertThrows(EmployeeNotFoundException.class,
                () -> out.getMinSalaryByDepartment(5));
    }

    @ParameterizedTest
    @MethodSource("setArgumentsForMethodSumSalary")
    public void shouldReturnSumSalaryByDepartment (
            Integer departmentId,
            Integer sumSalary) {
        when(serviceMock.getEmployeeList()).thenReturn(FULL_EMPLOYEE_LIST);

        assertEquals(out.getSumSalaryByDepartment(departmentId), sumSalary);
    }

    @Test
    public void shouldThrowExceptionIfIllegalDepartmentIdAndReturnZeroIfNotFoundDepartmentInSumMethod () {
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getSumSalaryByDepartment(LESS_DEPARTMENT_ID));
        assertThrows(IllegalDepartmentIdException.class,
                () -> out.getSumSalaryByDepartment(GREAT_DEPARTMENT_ID));

        when(serviceMock.getEmployeeList()).thenReturn(DEFAULT_EMPLOYEE_LIST);

        assertEquals(0, out.getSumSalaryByDepartment(5));
    }

    @Test
    public void shouldReturnEmployeeMapByDepartment () {
        when(serviceMock.getEmployeeList()).thenReturn(FULL_EMPLOYEE_LIST);

        assertEquals(out.getAllEmployeesMap(), EMPLOYEE_MAP);
    }

    public static Stream<Arguments> setArgumentsForMethodGetListEmployeeByDepartment () {
        return Stream.of(
                Arguments.of(FULL_EMPLOYEE_LIST, 1, DEP_ONE_EMPLOYEES),
                Arguments.of(FULL_EMPLOYEE_LIST, 2, DEP_TWO_EMPLOYEES),
                Arguments.of(FULL_EMPLOYEE_LIST, 3, DEP_THREE_EMPLOYEES),
                Arguments.of(FULL_EMPLOYEE_LIST, 4, DEP_FOUR_EMPLOYEES),
                Arguments.of(FULL_EMPLOYEE_LIST, 5, DEP_FIFE_EMPLOYEES),
                Arguments.of(DEFAULT_EMPLOYEE_LIST, 5, EMPTY_EMPLOYEE_LIST)
        );
    }

    public static Stream<Arguments> setArgumentsForMethodMaxSalary () {
        return Stream.of(
                Arguments.of(1, DEP_ONE_MAX_SALARY),
                Arguments.of(2, DEP_TWO_MAX_SALARY),
                Arguments.of(3, DEP_THREE_MAX_SALARY),
                Arguments.of(4, DEP_FOUR_MAX_SALARY),
                Arguments.of(5, DEP_FIFE_MAX_SALARY)
        );
    }

    public static Stream<Arguments> setArgumentsForMethodMinSalary () {
        return Stream.of(
                Arguments.of(1, DEP_ONE_MIN_SALARY),
                Arguments.of(2, DEP_TWO_MIN_SALARY),
                Arguments.of(3, DEP_THREE_MIN_SALARY),
                Arguments.of(4, DEP_FOUR_MIN_SALARY),
                Arguments.of(5, DEP_FIFE_MIN_SALARY)
        );
    }

    public static Stream<Arguments> setArgumentsForMethodSumSalary () {
        return Stream.of(
                Arguments.of(1, DEP_ONE_SUM_SALARY),
                Arguments.of(2, DEP_TWO_SUM_SALARY),
                Arguments.of(3, DEP_THREE_SUM_SALARY),
                Arguments.of(4, DEP_FOUR_SUM_SALARY),
                Arguments.of(5, DEP_FIFE_SUM_SALARY)
        );
    }

}
