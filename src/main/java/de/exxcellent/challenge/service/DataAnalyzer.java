package de.exxcellent.challenge.service;

import de.exxcellent.challenge.io.DataReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

// Analyzes loaded data; Can be extended with further functions
public class DataAnalyzer {

    // Finds row with min difference between two values
    public String findMinDifference(DataReader reader, String keyCol, String col1, String col2) throws IOException {
        List<Map<String, String>> rows = reader.readData();

        Map<String, String> minRow = null;
        double minDiff = Double.MAX_VALUE;

        for (Map<String, String> row : rows) {
            String cell1 = row.get(col1);
            String cell2 = row.get(col2);

            // Ignore row if a cell is empty
            if (cell1 == null || cell1.isEmpty() || cell2 == null || cell2.isEmpty()) {
                continue;
            }

            Double v1 = parseDoubleSafe(cell1);
            Double v2 = parseDoubleSafe(cell2);

            // Ignore row if parsing fails
            if (v1 == null || v2 == null) {
                continue;
            }

            double diff = Math.abs(v1 - v2);

            if (diff < minDiff) {
                minDiff = diff;
                minRow = row;
            }
        }

        // Returning "n/a" if diff could not be calculated for any row
        if (minRow == null) {
            return "n/a";
        } else {
            return minRow.get(keyCol);
        }
    }

    // Parsing Strings to Double
    private Double parseDoubleSafe(String cell) {
        if (cell == null) return null;

        String cleaned = cell.replaceAll("[^0-9.-]", "");
        if (cleaned.isEmpty()) return null;

        try {
            return Double.parseDouble(cleaned);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}