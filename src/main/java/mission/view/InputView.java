package mission.view;

import api.Console;
import mission.util.InputIngredientParser;
import java.util.List;

public class InputView {
    public static List<String> readIngredients() {
        System.out.println("재료를 입력해주세요.");
        System.out.print("> ");

        String input = Console.readLine();
        return InputIngredientParser.parse(input);
    }
}
