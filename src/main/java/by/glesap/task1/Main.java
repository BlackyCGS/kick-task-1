package by.glesap.task1;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.parser.CustomIntParser;
import by.glesap.task1.parser.impl.CustomIntParserImpl;
import by.glesap.task1.reader.CustomFileReader;
import by.glesap.task1.reader.impl.CustomFileReaderImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
  public static void main(String[] args) throws IntArrayException, IOException {
    Logger logger = LoggerFactory.getLogger(Main.class);
    logger.info("Logger for {} initialized", Main.class.getSimpleName());
    IntArrayFactory intArrayFactory = new IntArrayFactoryImpl();
    CustomFileReader fileReader = new CustomFileReaderImpl();
    List<String> lines = fileReader.readFile("data/input.txt");
    CustomIntParser parser = new CustomIntParserImpl();
    List<IntArray> arrays = new ArrayList<>();
    for (String line : lines) {
      try {
        arrays.add(intArrayFactory.createIntArray(parser.parseIntArray(line)));
      }
      catch (IntArrayFactoryIllegalArgumentsException e) {
        logger.error(e.getMessage());
        return;
      }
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