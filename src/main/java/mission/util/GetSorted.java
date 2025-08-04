package mission.util;

import java.util.*;
import java.util.stream.Collectors;

public class GetSorted {

    public static List<String> toSortedList(
            Map<Integer, Integer> cuisineIngredientCount,
            Map<Integer, String> cuisineIdToName
    ) {
        return cuisineIngredientCount.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue())) // 재료 개수 기준 내림차순
                .map(entry -> {
                    String cuisineName = cuisineIdToName.get(entry.getKey());
                    return cuisineName + " (" + entry.getValue() + "개 재료 필요)";
                })
                .collect(Collectors.toList());
    }
}
