package com.pluralsight;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NameFormatterTest {

    @Test
    public void format_twoNames_returnsLastCommaFirst() {
        String result = NameFormatter.format("Mel", "Johnson");
        assertEquals("Johnson, Mel", result);
    }

    @Test
    public void format_fullDetails_returnsCorrectFormat() {
        String result = NameFormatter.format("Dr.", "Mel", "B", "Johnson", "PhD");
        assertEquals("Dr. Mel B Johnson, PhD", result);
    }
}