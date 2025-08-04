package mission.exception;

public enum CsvErrorCode {
    FILE_NOT_FOUND("CSV 파일을 찾을 수 없습니다."),
    EMPTY_FILE("빈 CSV 파일입니다."),
    INVALID_FORMAT("CSV 형식이 잘못되었습니다.");

    private final String message;

    CsvErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}


