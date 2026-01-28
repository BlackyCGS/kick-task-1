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

class FindBySumGreaterThanSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();
  private final IntArrayOperation operation = new IntArrayOperationImpl();

  @Test
  void givenIntArray_whenFindBySumGreaterThanSpecification_thenCorrect() throws IntArrayFactoryIllegalArgumentsException, IntArrayException {
    IntArray baseArray = factory.createIntArray(new int[]{1, 2, 3});
    baseArray.addObserver(new IntArrayObserverImpl());
    IntArray sumEqual = factory.createIntArray(new int[]{1, 2, 3});
    sumEqual.addObserver(new IntArrayObserverImpl());
    IntArray sumGreater = factory.createIntArray(new int[]{2, 2, 3});
    sumGreater.addObserver(new IntArrayObserverImpl());
    IntArray sumLess = factory.createIntArray(new int[]{1, 2, 0});
    sumLess.addObserver(new IntArrayObserverImpl());
    FindBySumGreaterThanSpecification specification =
            new FindBySumGreaterThanSpecification(operation.findSum(baseArray).get());
    assertTrue(specification.matches(sumGreater));
    assertFalse(specification.matches(sumLess));
    assertFalse(specification.matches(sumEqual));
  }
}
