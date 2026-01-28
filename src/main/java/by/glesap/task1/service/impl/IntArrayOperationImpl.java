package by.glesap.task1.service.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.service.IntArrayOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class IntArrayOperationImpl implements IntArrayOperation {

  private static final Logger logger =
          LoggerFactory.getLogger(IntArrayOperationImpl.class);

  @Override
  public Optional<Integer> findMin(IntArray array) throws IntArrayException {
    logger.info("findMin(IntArray array) called");
    if (array.getSize() == 0) {
      return Optional.empty();
    }
    int min = array.get(0);
    for (int i = 1; i < array.getSize(); i++) {
      if (array.get(i) < min) {
        min = array.get(i);
      }
    }
    return Optional.of(min);
  }

  @Override
  public Optional<Integer> findMax(IntArray array) throws IntArrayException {
    if (array.getSize() == 0) {
      return Optional.empty();
    }
    logger.info("findMax(IntArray array) called");
    int max = array.get(0);
    for (int i = 1; i < array.getSize(); i++) {
      if (array.get(i) > max) {
        max = array.get(i);
      }
    }
    return Optional.of(max);
  }

  @Override
  public Optional<Double> findSum(IntArray array) throws IntArrayException {
    logger.info("findSum(IntArray array) called");
    if (array.getSize() == 0) {
      return Optional.empty();
    }
    double sum = 0;
    for (int i = 0; i < array.getSize(); i++) {
      sum += array.get(i);
    }
    return Optional.of(sum);
  }

  @Override
  public Optional<Float> findAvg(IntArray array) throws IntArrayException {
    logger.info("findAvg(IntArray array) called");
    Optional<Double> sum = findSum(array);
    if (sum.isPresent()) {
      Float avg = sum.get().floatValue() / array.getSize();
      return Optional.of(avg);
    }
    return Optional.empty();
  }
}
