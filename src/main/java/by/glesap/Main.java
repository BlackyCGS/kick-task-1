package by.glesap;

import by.glesap.entity.IntArray;
import by.glesap.factory.IntArrayFactory;
import by.glesap.factory.impl.IntArrayFactoryImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    public static void main(String[] args) {
        Logger logger = LoggerFactory.getLogger(Main.class);
        logger.info("Logger for {} initialized", Main.class.getSimpleName());
        IntArrayFactory intArrayFactory = new IntArrayFactoryImpl();
        IntArray intArray = intArrayFactory.createIntArray(10);
        intArray.set(1,1);
        logger.info("intArray[1] = {}", intArray.get(1));
    }
}