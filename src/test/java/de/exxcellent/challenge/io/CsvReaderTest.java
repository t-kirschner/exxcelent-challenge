package de.exxcellent.challenge.io;

import de.exxcellent.challenge.io.CsvReader;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class CsvReaderTest {

    @Test
    void testReadSimpleCsv() throws IOException {
        String csv = "Name,Age\nBerta,30\nBäda,25";
        CsvReader reader = new CsvReader(new StringReader(csv));

        List<Map<String, String>> data = reader.readData();

        assertEquals(2, data.size());

        assertEquals("Berta", data.get(0).get("Name"));
        assertEquals("30", data.get(0).get("Age"));

        assertEquals("Bäda", data.get(1).get("Name"));
        assertEquals("25", data.get(1).get("Age"));
    }

    @Test
    void testEmptyFileReturnsEmptyList() throws IOException {
        String csv = "";
        CsvReader reader = new CsvReader(new StringReader(csv));

        List<Map<String, String>> data = reader.readData();

        assertTrue(data.isEmpty());
    }

    @Test
    void testRowWithMissingValues() throws IOException {
        String csv = "Name,Age,City\nBerta,30\nBäda,25,Ulm";
        CsvReader reader = new CsvReader(new StringReader(csv));

        List<Map<String, String>> data = reader.readData();

        assertEquals(2, data.size());

        // First row has no "City"
        assertEquals("Berta", data.get(0).get("Name"));
        assertEquals("30", data.get(0).get("Age"));
        assertNull(data.get(0).get("City"));

        // Second row has all values
        assertEquals("Bäda", data.get(1).get("Name"));
        assertEquals("25", data.get(1).get("Age"));
        assertEquals("Ulm", data.get(1).get("City"));
    }

    @Test
    void testReadingFromResource() throws IOException {
        CsvReader reader = CsvReader.fromResource("testdata.csv");

        List<Map<String, String>> data = reader.readData();

        assertEquals(2, data.size());

        assertEquals("A", data.get(0).get("Key"));
        assertEquals("1", data.get(0).get("Value"));

        assertEquals("B", data.get(1).get("Key"));
        assertEquals("2", data.get(1).get("Value"));
    }
}