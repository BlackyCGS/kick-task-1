package by.glesap.task1.factory.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.validator.ArrayValidator;
import by.glesap.task1.validator.impl.ArrayValidatorImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntArrayFactoryImpl implements IntArrayFactory {

  private static final Logger logger = LoggerFactory.getLogger(IntArrayFactoryImpl.class);
  private final ArrayValidator arrayValidator = new ArrayValidatorImpl();


  @Override
  public IntArray createEmptyIntArray(int size) {
    logger.info("createIntArray(int size) called");
    return new IntArray(size);
  }

  @Override
  public IntArray createIntArray(int[] array) throws IntArrayFactoryIllegalArgumentsException {
    logger.info("createIntArray(int[] array) called");
    if (!arrayValidator.isArrayValid(array)) {
      logger.error("Array is invalid in createIntArray(int[] array)");
      throw new IntArrayFactoryIllegalArgumentsException("Array is invalid");
    }
    return new IntArray(array);
  }

  @Override
  public IntArray createIntArrayWithSizeLimit(int[] array, int size) throws IntArrayFactoryIllegalArgumentsException {
    logger.info("createIntArray(int[] array, int size) called");
    if (size <= 0) {
      logger.error("size is invalid in createIntArray(int[] array, int size)");
      throw new IntArrayFactoryIllegalArgumentsException("Size must be greater than 0");
    }
    int[] newArray = new int[size];
    if (!arrayValidator.isArrayValid(array)) {
      logger.error("Array is invalid in createIntArray(int[] array, int size)");
      throw new IntArrayFactoryIllegalArgumentsException("Array is invalid");
    }
    System.arraycopy(array, 0, newArray, 0, size);
    return new IntArray(newArray);
  }

}
