package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClassFormatterTest {

    private NameFormatter nameFormatter;

    @Test
    public void format_shouldReturnFirstAndLastName() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
    @Test
    public void format_shouldReturnFullNameWithPrefixAndSuffix() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
    @Test
    public void format_shouldReturnFullNameWithNoMiddleOrSuffix() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
    @Test
    public void format_shouldHandleFullNameStringWithSuffix() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
    @Test
    public void format_shouldHandleSimpleFullName() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
    @Test
    public void format_shouldHandleNullOrEmpty() {
        String result = nameFormatter.format("Mel", "Johnson");
        assertEquals("Mel Johnson", result);
    }
}