package mission.service;

import java.util.*;
import mission.util.GetSorted;

public class SuggestCuisines {
    private final Map<String, Integer> ingredientNameToId;
    private final Map<Integer, Set<Integer>> cuisineIdToIngredients; // 요리 -> 필요한 재료들
    private final Map<Integer, String> cuisineIdToName;

    public SuggestCuisines(
            Map<String, Integer> ingredientNameToId,
            Map<Integer, Set<Integer>> cuisineIdToIngredients,
            Map<String, Integer> cuisineNameToId
    ) {
        this.ingredientNameToId = ingredientNameToId;
        this.cuisineIdToIngredients = cuisineIdToIngredients;
        this.cuisineIdToName = new HashMap<>();
        for (Map.Entry<String, Integer> entry : cuisineNameToId.entrySet()) {
            this.cuisineIdToName.put(entry.getValue(), entry.getKey());
        }
    }

    public List<String> suggestCuisines(List<String> inputIngredientNames) {
        // 입력된 재료 이름 → 재료 ID Set 변환
        Set<Integer> inputIngredientIds = new HashSet<>();
        for (String name : inputIngredientNames) {
            Integer id = ingredientNameToId.get(name);
            if (id != null) inputIngredientIds.add(id);
        }

        // 요리 ID → (필요 재료 수) 를 저장 (단, 모든 재료를 포함하는 요리만)
        Map<Integer, Integer> fullMatchCuisines = new HashMap<>();

        for (Map.Entry<Integer, Set<Integer>> entry : cuisineIdToIngredients.entrySet()) {
            Integer cuisineId = entry.getKey();
            Set<Integer> requiredIngredients = entry.getValue();

            if (inputIngredientIds.containsAll(requiredIngredients)) {
                // 모든 재료를 가지고 있는 경우만 포함, 정렬을 위해 재료 수 기록
                fullMatchCuisines.put(cuisineId, requiredIngredients.size());
            }
        }

        return GetSorted.toSortedList(fullMatchCuisines, cuisineIdToName);
    }

}
