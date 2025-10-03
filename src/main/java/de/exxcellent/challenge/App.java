package de.exxcellent.challenge;

import de.exxcellent.challenge.io.CsvReader;
import de.exxcellent.challenge.io.DataReader;
import de.exxcellent.challenge.service.DataAnalyzer;

import java.io.FileNotFoundException;
import java.io.IOException;

public final class App {

    /**
     * Entry point
     * Accepts CLI arguments to choose the mode:
     * --weather <file>   -> analyze weather data
     * --football <file>  -> analyze football data
     */

    public static void main(String... args) {
        if (args.length < 2) {
            System.out.println("Expected arguments: --weather weather.csv OR --football football.csv");
            return;
        }

        String mode = args[0];
        String fileName = args[1];
        DataAnalyzer analyzer = new DataAnalyzer();

        try {
            switch (mode) {
                case "--weather": {
                    DataReader weatherReader = CsvReader.fromResource(fileName);
                    String result = analyzer.findMinDifference(weatherReader, "Day", "MxT", "MnT");
                    System.out.printf("Day with smallest temperature spread : %s%n", result);
                    break;
                }
                case "--football": {
                    DataReader footballReader = CsvReader.fromResource(fileName);
                    String result = analyzer.findMinDifference(footballReader, "Team", "Goals", "Goals Allowed");
                    System.out.printf("Team with smallest goal spread       : %s%n", result);
                    break;
                }
                default:
                    System.out.println("Unknown mode: " + mode);
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + fileName);
        } catch (IOException e) {
            System.err.println("Error reading file: " + fileName);
        } catch (Exception e) {
            System.err.println("Fatal error in coding skills...call Tobi!");
            e.printStackTrace();
        }
    }
}