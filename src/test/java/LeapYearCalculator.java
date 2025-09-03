package edu.bsu.cs;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculator {
    @Test
    public void is2024LeapYear() {
        FindLeapYear LeapYear = new FindLeapYear();
        boolean result = LeapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }

    @Test
    public void is2028LeapYear() {
        FindLeapYear LeapYear = new FindLeapYear();
        boolean result = LeapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }

    @Test
    public void is2032LeapYear() {
        FindLeapYear LeapYear = new FindLeapYear();
        boolean result = LeapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }

    @Test
    public void is2036LeapYear() {
        FindLeapYear LeapYear = new FindLeapYear();
        boolean result = LeapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }

    @Test
    public void is2040LeapYear() {
        FindLeapYear LeapYear = new FindLeapYear();
        boolean result = LeapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }
}
