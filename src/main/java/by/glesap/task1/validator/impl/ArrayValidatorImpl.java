package by.glesap.task1.validator.impl;

import by.glesap.task1.validator.ArrayValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArrayValidatorImpl implements ArrayValidator {

  private static final Logger logger = LoggerFactory.getLogger(ArrayValidatorImpl.class);

  @Override
  public boolean isArrayValid(int[] array) {
    logger.info("isArrayValid(int[] array) call");
    return array != null;
  }

}
