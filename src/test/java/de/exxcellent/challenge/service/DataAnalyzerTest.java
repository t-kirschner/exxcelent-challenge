package de.exxcellent.challenge.service;

import de.exxcellent.challenge.io.DataReader;
import de.exxcellent.challenge.service.DataAnalyzer;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DataAnalyzerTest {

    // Simulating DataReader without reading real csv
    private static class MockDataReader implements DataReader {
        private final List<Map<String, String>> data;

        MockDataReader(List<Map<String, String>> data) {
            this.data = data;
        }

        @Override
        public List<Map<String, String>> readData() throws IOException {
            return data;
        }
    }

    private final DataAnalyzer analyzer = new DataAnalyzer();

    @Test
    void testWeatherWithIntegersAndNegativeTemperatures() throws IOException {
        List<Map<String, String>> weatherData = new ArrayList<>();
        weatherData.add(Map.of("Day", "1", "MxT", "10", "MnT", "-2")); // diff 12
        weatherData.add(Map.of("Day", "2", "MxT", "5", "MnT", "0"));   // diff 5
        weatherData.add(Map.of("Day", "3", "MxT", "-1", "MnT", "-3")); // diff 2

        DataReader mockReader = new MockDataReader(weatherData);

        String result = analyzer.findMinDifference(mockReader, "Day", "MxT", "MnT");
        assertEquals("3", result);
    }

    @Test
    void testFootballWithNegativeDifferences() throws IOException {
        List<Map<String, String>> footballData = new ArrayList<>();
        footballData.add(Map.of("Team", "60Muenchen", "Goals", "5", "Goals Allowed", "6"));    // diff 1
        footballData.add(Map.of("Team", "FCbolzplatz", "Goals", "3", "Goals Allowed", "7"));    // diff 4
        footballData.add(Map.of("Team", "diewildenkerle", "Goals", "8", "Goals Allowed", "10")); // diff 2

        DataReader mockReader = new MockDataReader(footballData);

        String result = analyzer.findMinDifference(mockReader, "Team", "Goals", "Goals Allowed");
        assertEquals("60Muenchen", result);
    }

    @Test
    void testMixedIntegerAndNegativeValues() throws IOException {
        List<Map<String, String>> mixedData = new ArrayList<>();
        mixedData.add(Map.of("Day", "1", "MxT", "15", "MnT", "10")); // diff 5
        mixedData.add(Map.of("Day", "2", "MxT", "-3", "MnT", "-7")); // diff 4
        mixedData.add(Map.of("Day", "3", "MxT", "7", "MnT", "7"));   // diff 0

        DataReader mockReader = new MockDataReader(mixedData);

        String result = analyzer.findMinDifference(mockReader, "Day", "MxT", "MnT");
        assertEquals("3", result);
    }
}