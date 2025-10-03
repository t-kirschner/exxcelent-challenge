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

}
