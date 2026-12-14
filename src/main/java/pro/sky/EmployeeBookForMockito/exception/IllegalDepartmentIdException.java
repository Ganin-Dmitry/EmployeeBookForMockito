package pro.sky.EmployeeBookForMockito.exception;

public class IllegalDepartmentIdException extends RuntimeException {
    public IllegalDepartmentIdException() {
    }
    public IllegalDepartmentIdException(String message) {
        super(message);
    }
    public IllegalDepartmentIdException(String message, Throwable cause) {
        super(message, cause);
    }
    public IllegalDepartmentIdException(Throwable cause) {
        super(cause);
    }
    public IllegalDepartmentIdException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
