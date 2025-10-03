package de.exxcellent.challenge.io;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

// Reads csv files
public class CsvReader implements DataReader {
    private final BufferedReader reader;

    public CsvReader(Reader reader) {
        this.reader = new BufferedReader(reader);
    }

    // Mapping keys and values for each row
    @Override
    public List<Map<String, String>> readData() throws IOException {
        String headerLine = reader.readLine();
        if (headerLine == null) {
            return Collections.emptyList();
        }
        String[] headers = headerLine.split(",");

        List<Map<String, String>> rows = new ArrayList<>();
        String line;
        while ((line = reader.readLine()) != null) {
            String[] values = line.split(",");
            Map<String, String> row = new HashMap<>();
            for (int i = 0; i < headers.length && i < values.length; i++) {
                row.put(headers[i].trim(), values[i].trim());
            }
            rows.add(row);
        }
        return rows;
    }
}
