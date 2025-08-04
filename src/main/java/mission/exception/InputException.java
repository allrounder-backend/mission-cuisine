package mission.exception;

public class InputException extends RuntimeException {
    private final InputErrorCode errorCode;

    public InputException(InputErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public InputErrorCode getErrorCode() {
        return errorCode;
    }
}
