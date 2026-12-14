package pro.sky.EmployeeBookForMockito.constants;

import pro.sky.EmployeeBookForMockito.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeBookConstants {
    //Варианты имен
    public static String DEFAULT_FIRST_NAME = "Иван";
    public static String TWO_FIRST_NAME = "Олег";
    public static String RANDOM_CASE_NAME = "ИвАн";
    public static String ILLEGAL_NAME = "Иван1#@%$*&";
    public static String EMPTY_NAME = "";

    //Варианты фамилий
    public static String DEFAULT_LAST_NAME = "Иванов";
    public static String TWO_LAST_NAME = "Сидоров";

    //Варианты зарплат
    public static Integer DEFAULT_SALARY = 50000;
    public static Integer TWO_SALARY = 40000;

    //Варианты ID отделов
    public static Integer DEFAULT_DEPARTMENT_ID = 3;
    public static Integer TWO_DEPARTMENT_ID = 2;
    public static Integer GREAT_DEPARTMENT_ID = 6;
    public static Integer LESS_DEPARTMENT_ID = 0;

    //Вырианты списков сотрудников
    public static List<Employee> FULL_EMPLOYEE_LIST = new ArrayList<>(List.of(
            new Employee("Дмитрий", "Тумаков", 300000, 1),
            new Employee("Павел", "Адмиралов", 290000, 1),
            new Employee("Арина", "Ганина", 50000, 2),
            new Employee("Ольга", "Конокина", 48000, 2),
            new Employee("Дмитрий", "Ганин", 120000, 3),
            new Employee("Арсений", "Ганин", 100000, 3),
            new Employee("Владислав", "Тузов", 80000, 4),
            new Employee("Ксения", "Грошева", 90000, 4),
            new Employee("Владислав", "Грошев", 85000, 5),
            new Employee("Даниил", "Конокин", 50000, 5)));

    public static List<Employee> DEFAULT_EMPLOYEE_LIST = new ArrayList<>(List.of(
            new Employee("Дмитрий", "Тумаков", 300000, 1),
            new Employee("Павел", "Адмиралов", 290000, 1),
            new Employee("Арина", "Ганина", 50000, 2),
            new Employee("Дмитрий", "Ганин", 120000, 3),
            new Employee("Ксения", "Грошева", 90000, 4)));

    public static List<Employee> DEP_ONE_EMPLOYEES = new ArrayList<>(List.of(
            new Employee("Дмитрий", "Тумаков", 300000, 1),
            new Employee("Павел", "Адмиралов", 290000, 1)));

    public static List<Employee> DEP_TWO_EMPLOYEES = new ArrayList<>(List.of(
            new Employee("Арина", "Ганина", 50000, 2),
            new Employee("Ольга", "Конокина", 48000, 2)));

    public static List<Employee> DEP_THREE_EMPLOYEES = new ArrayList<>(List.of(
            new Employee("Дмитрий", "Ганин", 120000, 3),
            new Employee("Арсений", "Ганин", 100000, 3)));

    public static List<Employee> DEP_FOUR_EMPLOYEES = new ArrayList<>(List.of(
            new Employee("Владислав", "Тузов", 80000, 4),
            new Employee("Ксения", "Грошева", 90000, 4)));

    public static List<Employee> DEP_FIFE_EMPLOYEES = new ArrayList<>(List.of(
            new Employee("Владислав", "Грошев", 85000, 5),
            new Employee("Даниил", "Конокин", 50000, 5)));

    public static List<Employee> EMPTY_EMPLOYEE_LIST = new ArrayList<>();

    //Подсчет максимальной ЗП по отделам
    public static Integer DEP_ONE_MAX_SALARY = 300000;
    public static Integer DEP_TWO_MAX_SALARY = 50000;
    public static Integer DEP_THREE_MAX_SALARY = 120000;
    public static Integer DEP_FOUR_MAX_SALARY = 90000;
    public static Integer DEP_FIFE_MAX_SALARY = 85000;

    //Подсчет минимальной ЗП по отделам
    public static Integer DEP_ONE_MIN_SALARY = 290000;
    public static Integer DEP_TWO_MIN_SALARY = 48000;
    public static Integer DEP_THREE_MIN_SALARY = 100000;
    public static Integer DEP_FOUR_MIN_SALARY = 80000;
    public static Integer DEP_FIFE_MIN_SALARY = 50000;

    //Подсчет суммы ЗП по отделам
    public static Integer DEP_ONE_SUM_SALARY = 590000;
    public static Integer DEP_TWO_SUM_SALARY = 98000;
    public static Integer DEP_THREE_SUM_SALARY = 220000;
    public static Integer DEP_FOUR_SUM_SALARY = 170000;
    public static Integer DEP_FIFE_SUM_SALARY = 135000;

    //Map сотрудников по отделам на основе полного списка сотрудников
    public static Map<Integer, List<Employee>> EMPLOYEE_MAP = new HashMap<>(Map.of(
            1, DEP_ONE_EMPLOYEES,
            2, DEP_TWO_EMPLOYEES,
            3, DEP_THREE_EMPLOYEES,
            4, DEP_FOUR_EMPLOYEES,
            5, DEP_FIFE_EMPLOYEES));
}
