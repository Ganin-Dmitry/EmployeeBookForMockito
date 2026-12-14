package pro.sky.EmployeeBookForMockito.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static pro.sky.EmployeeBookForMockito.constants.EmployeeBookConstants.*;

public class EmployeeTest {

    private Employee employee1;
    private Employee employee2;

    @BeforeEach
    public void initEmployees () {
        employee1 = new Employee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, DEFAULT_SALARY, DEFAULT_DEPARTMENT_ID);
        employee2 = new Employee(DEFAULT_FIRST_NAME, DEFAULT_LAST_NAME, TWO_SALARY, TWO_DEPARTMENT_ID);
    }

    @Test
    public void checkMethodEqualsAndHashCodeTest () {
        Employee employee3 = new Employee(TWO_FIRST_NAME, TWO_LAST_NAME, TWO_SALARY, TWO_DEPARTMENT_ID);

        assertEquals(employee1, employee2);
        assertNotEquals(employee1, employee3);
        assertEquals(employee1.hashCode(), employee2.hashCode());
    }

    @Test
    public void checkCounterInConstructorTest () {
        assertEquals(employee1.getId() + 1, employee2.getId());
    }
}
