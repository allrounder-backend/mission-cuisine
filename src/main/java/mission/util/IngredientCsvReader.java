package mission.util;

import mission.exception.CsvErrorCode;
import mission.exception.CsvException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class IngredientCsvReader extends CsvReader<Map<String, Integer>> {

    @Override
    public Map<String, Integer> read() throws IOException {
        Map<String, Integer> ingredients = new HashMap<>();

        InputStream is = getClass().getClassLoader().getResourceAsStream("Ingredient.csv");
        if (is == null) {
            throw new CsvException(CsvErrorCode.FILE_NOT_FOUND);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line = br.readLine(); // skip header
            if (line == null || line.trim().isEmpty()) {
                throw new CsvException(CsvErrorCode.EMPTY_FILE);
            }

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 3) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }

                try {
                    int ingredientId = Integer.parseInt(values[0].trim());
                    String ingredientName = values[1].trim();
                    ingredients.put(ingredientName, ingredientId);
                } catch (NumberFormatException e) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }
            }
        }

        return ingredients;
    }
}
