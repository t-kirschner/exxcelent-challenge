package de.exxcellent.challenge.io;

import java.util.Map;
import java.util.List;
import java.io.IOException;


// Interface for loading data from all data sources
public interface DataReader {
    List<Map<String, String>> readData() throws IOException;
}
