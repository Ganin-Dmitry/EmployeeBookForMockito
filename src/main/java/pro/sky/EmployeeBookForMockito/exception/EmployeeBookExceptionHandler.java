package pro.sky.EmployeeBookForMockito.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EmployeeBookExceptionHandler {
    @ExceptionHandler(EmployeeAlreadyAddedException.class)
    public String alreadyAdded () {
        System.out.println("Работник уже добавлен");
        return "Работник уже добавлен";
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public String notFound () {
        System.out.println("Работник не найден");
        return "Работник не найден";
    }

    @ExceptionHandler(EmployeeStorageIsFullException.class)
    public String storageIsFull () {
        System.out.println("Хранилище полносью заполнено");
        return "Хранилище полносью заполнено";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String illegalArgument () {
        System.out.println("В именах присутствуют запрещенные символы");
        return "В именах присутствуют запрещенные символы";
    }

    @ExceptionHandler(IllegalDepartmentIdException.class)
    public String illegalDepartmentId () {
        System.out.println("Не существует такого отдела");
        return "Не существует такого отдела";
    }

    @ExceptionHandler(NullPointerException.class)
    public String nullPointer () {
        System.out.println("Аргументы поданы с ошибкой");
        return "Аргументы поданы с ошибкой";
    }
}
