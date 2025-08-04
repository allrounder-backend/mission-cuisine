package mission.exception;

public class CsvException extends RuntimeException {
    private final CsvErrorCode errorType;

    public CsvException(CsvErrorCode errorType) {
        super(errorType.getMessage());
        this.errorType = errorType;
    }

    public CsvErrorCode getErrorCode() {
        return errorType;
    }
}
