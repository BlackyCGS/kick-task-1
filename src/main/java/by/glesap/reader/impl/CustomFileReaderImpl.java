package by.glesap.reader.impl;

import by.glesap.reader.CustomFileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class CustomFileReaderImpl implements CustomFileReader {
    private final Logger logger = LoggerFactory.getLogger(CustomFileReaderImpl.class);
    private static final String FILENAME = "public/input.txt";

    @Override
    public List<String> readFile() {
        logger.info("readFile() called");
        List<String> list;
        try {
            Path path = Paths.get(FILENAME);
            list = Files.readAllLines(path);
            logger.info("File {} read successfully", FILENAME);
            return list;
        } catch (IOException e) {
            logger.error(e.getMessage());
            return new ArrayList<>();
        }

    }
}
