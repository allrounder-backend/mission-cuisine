package mission.util;

import mission.exception.CsvErrorCode;
import mission.exception.CsvException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class RecipeCsvReader extends CsvReader<Map<Integer, Set<Integer>>> {

    @Override
    public Map<Integer, Set<Integer>> read() throws IOException {
        Map<Integer, Set<Integer>> cuisineToIngredients = new HashMap<>();

        InputStream is = getClass().getClassLoader().getResourceAsStream("Recipe.csv");
        if (is == null) {
            throw new CsvException(CsvErrorCode.FILE_NOT_FOUND);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String header = br.readLine(); // 헤더 스킵
            if (header == null || header.trim().isEmpty()) {
                throw new CsvException(CsvErrorCode.EMPTY_FILE);
            }

            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 2) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }

                try {
                    int cuisineId = Integer.parseInt(values[0].trim());
                    int ingredientId = Integer.parseInt(values[1].trim());

                    cuisineToIngredients
                            .computeIfAbsent(cuisineId, k -> new HashSet<>())
                            .add(ingredientId);
                } catch (NumberFormatException e) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }
            }
        }

        return cuisineToIngredients;
    }
}
