package de.exxcellent.challenge;

import org.junit.jupiter.api.*;
import java.io.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

class AppTest {

    // Saving output stream for later use
    private final PrintStream originalOut = System.out;

    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUpStreams() {
        // Redirect System.out to a ByteArrayOutputStream
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        // Restore original System.out for further use
        System.setOut(originalOut);
    }

    // Testing both modi
    @Test
    void runWeather_shouldPrintDayWithSmallestSpread() {
        App.main("--weather", "weather.csv");

        String output = outContent.toString();

        // Check if output contains the expected line
        assertTrue(output.contains("Day with smallest temperature spread"),
                "Wrong output: " + output);
    }

    @Test
    void runFootball_shouldPrintTeamWithSmallestGoalSpread() {
        App.main("--football", "football.csv");

        String output = outContent.toString();

        // Check if output contains the expected line
        assertTrue(output.contains("Team with smallest goal spread"),
                "Wrong output: " + output);
    }
}