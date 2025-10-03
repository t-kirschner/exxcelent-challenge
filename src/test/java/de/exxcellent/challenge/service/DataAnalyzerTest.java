package de.exxcellent.challenge.service;

import de.exxcellent.challenge.io.DataReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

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
}
