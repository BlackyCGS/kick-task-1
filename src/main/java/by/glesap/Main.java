package by.glesap;

import by.glesap.entity.IntArray;
import by.glesap.factory.IntArrayFactory;
import by.glesap.factory.impl.IntArrayFactoryImpl;
import by.glesap.parser.CustomIntParser;
import by.glesap.parser.impl.CustomIntParserImpl;
import by.glesap.reader.CustomFileReader;
import by.glesap.reader.impl.CustomFileReaderImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Logger logger = LoggerFactory.getLogger(Main.class);
        logger.info("Logger for {} initialized", Main.class.getSimpleName());
        IntArrayFactory intArrayFactory = new IntArrayFactoryImpl();
        CustomFileReader fileReader = new CustomFileReaderImpl();
        List<String> lines = fileReader.readFile();
        CustomIntParser parser = new CustomIntParserImpl();
        List<IntArray> arrays = new ArrayList<>();
        for (String line : lines) {
            arrays.add(intArrayFactory.createIntArray(parser.parseIntArray(line)));
        }
        for(IntArray array : arrays) {
            int size = array.getSize();
            logger.info("Array contents: ");
            for (int i = 0; i < size; i++) {
                logger.info("{} ", array.get(i));
            }
        }

    }
}