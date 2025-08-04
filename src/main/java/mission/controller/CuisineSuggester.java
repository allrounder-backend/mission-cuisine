package mission.controller;

import mission.service.SuggestCuisines;

import java.util.List;

public class CuisineSuggester {
    private final SuggestCuisines suggestCuisines;

    public CuisineSuggester(SuggestCuisines suggestCuisines) {
        this.suggestCuisines = suggestCuisines;
    }

    public List<String> suggestCuisine(List<String> inputIngredientNames) {
        return suggestCuisines.suggestCuisines(inputIngredientNames);
    }
}