package by.glesap.reader.impl;

import by.glesap.reader.CustomFileReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CustomFileReaderImplTest {

    CustomFileReader customFileReader;

    @BeforeEach
    void setUp() {
        customFileReader = new CustomFileReaderImpl();
    }

    @Test
    void givenInputFile_whenReadingFile_thenStringsShouldBeTheSame() {
        List<String> lines = customFileReader.readFile();
        assertEquals("1; 2; 3", lines.get(0));
        assertEquals("1; 2; x3; 6..5; 77", lines.get(1));
        assertEquals("", lines.get(2));
        assertEquals("11; 2", lines.get(3));
    }
}
