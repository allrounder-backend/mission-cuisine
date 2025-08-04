package mission;

import mission.service.SuggestCuisines;
import mission.util.*;
import mission.controller.CuisineSuggester;
import mission.view.InputView;
import mission.view.OutputView;
import mission.exception.CsvException;
import mission.exception.InputException;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        try {
            // CSV Reader 초기화 및 데이터 로드
            IngredientCsvReader ingredientReader = new IngredientCsvReader();
            RecipeCsvReader recipeReader = new RecipeCsvReader();
            CuisineCsvReader cuisineReader = new CuisineCsvReader();

            Map<String, Integer> ingredientMap = ingredientReader.read();
            Map<Integer, Set<Integer>> recipeMap = recipeReader.read();
            Map<String, Integer> cuisineMap = cuisineReader.read();

            // 추천 시스템 구성
            SuggestCuisines service = new SuggestCuisines(ingredientMap, recipeMap, cuisineMap);
            CuisineSuggester suggester = new CuisineSuggester(service);

            // 사용자 입력
            List<String> parsedIngredients = InputView.readIngredients();

            // 유효하지 않은 재료 검사
            List<String> invalids = parsedIngredients.stream()
                    .filter(name -> !ingredientMap.containsKey(name))
                    .toList();
            if (!invalids.isEmpty()) {
                throw new InputException(mission.exception.InputErrorCode.UNKNOWN_INGREDIENT);
            }

            // 추천 실행 및 출력
            List<String> results = suggester.suggestCuisine(parsedIngredients);
            OutputView.printRecommendations(results);

        } catch (CsvException e) {
            System.err.println("[CSV 오류] " + e.getErrorCode().getMessage());
        } catch (InputException e) {
            System.err.println("[입력 오류] " + e.getErrorCode().getMessage());
        } catch (Exception e) {
            System.err.println("[알 수 없는 오류] " + e.getMessage());
        }
    }
}
