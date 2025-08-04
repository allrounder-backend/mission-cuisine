package mission.util;

import mission.exception.InputErrorCode;
import mission.exception.InputException;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputIngredientParser {

    public static List<String> parse(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new InputException(InputErrorCode.EMPTY_INPUT);
        }

        if (!input.contains(",")) {
            throw new InputException(InputErrorCode.INVALID_FORMAT);
        }

        List<String> result = Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());

        if (result.isEmpty()) {
            throw new InputException(InputErrorCode.EMPTY_INPUT);
        }

        return result;
    }
}
