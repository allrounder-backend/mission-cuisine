package mission.util;

import mission.exception.CsvErrorCode;
import mission.exception.CsvException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class CuisineCsvReader extends CsvReader<Map<String, Integer>> {

    @Override
    public Map<String, Integer> read() throws IOException {
        Map<String, Integer> cuisines = new HashMap<>();

        InputStream is = getClass().getClassLoader().getResourceAsStream("Cuisine.csv");
        if (is == null) {
            throw new CsvException(CsvErrorCode.FILE_NOT_FOUND);
        }

        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String header = br.readLine(); // skip header
            if (header == null || header.trim().isEmpty()) {
                throw new CsvException(CsvErrorCode.EMPTY_FILE);
            }

            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length < 3) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }

                try {
                    int cuisineId = Integer.parseInt(values[0].trim());
                    String cuisineName = values[2].trim();
                    cuisines.put(cuisineName, cuisineId);
                } catch (NumberFormatException e) {
                    throw new CsvException(CsvErrorCode.INVALID_FORMAT);
                }
            }
        }

        return cuisines;
    }
}
