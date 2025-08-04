package mission.exception;

public enum InputErrorCode {
    EMPTY_INPUT("입력값이 비어 있습니다."),
    INVALID_FORMAT("입력 형식이 올바르지 않습니다. 쉼표(,)로 구분해주세요."),
    UNKNOWN_INGREDIENT("존재하지 않는 재료가 포함되어 있습니다.");

    private final String message;

    InputErrorCode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
