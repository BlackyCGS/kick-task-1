package by.glesap.task1.reader.impl;

import by.glesap.task1.reader.CustomFileReader;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CustomFileReaderImplTest {

  CustomFileReader customFileReader;

  @BeforeEach
  void setUp() {
    customFileReader = new CustomFileReaderImpl();
  }

  @Test
  void givenInputFile_whenReadingFile_thenStringsShouldBeTheSame() throws IOException {
    List<String> lines = customFileReader.readFile("data/input.txt");
    assertEquals("1; 2; 3", lines.get(0));
    assertEquals("1; 2; x3; 6..5; 77", lines.get(1));
    assertEquals("", lines.get(2));
    assertEquals("11; 2", lines.get(3));
  }
}
