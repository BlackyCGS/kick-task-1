package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.observer.impl.IntArrayObserverImpl;
import by.glesap.task1.service.IntArrayOperation;
import by.glesap.task1.service.impl.IntArrayOperationImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FindByAvgLessThanSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();
  private final IntArrayOperation operation = new IntArrayOperationImpl();

  @Test
  void givenIntArray_whenFindByAvgLessThanSpecification_thenCorrect() throws IntArrayFactoryIllegalArgumentsException, IntArrayException {
    IntArray baseArray = factory.createIntArray(new int[]{2, 2, 2});
    baseArray.addObserver(new IntArrayObserverImpl());
    IntArray avgEqual = factory.createIntArray(new int[]{2, 2, 2});
    avgEqual.addObserver(new IntArrayObserverImpl());
    IntArray avgGreater = factory.createIntArray(new int[]{3, 3, 3});
    avgGreater.addObserver(new IntArrayObserverImpl());
    IntArray avgLess = factory.createIntArray(new int[]{1, 1, 1});
    avgLess.addObserver(new IntArrayObserverImpl());
    FindByAvgLessThanSpecification specification =
            new FindByAvgLessThanSpecification(operation.findAvg(baseArray).get());
    assertFalse(specification.matches(avgEqual));
    assertFalse(specification.matches(avgGreater));
    assertTrue(specification.matches(avgLess));
  }
}
