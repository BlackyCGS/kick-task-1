package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.observer.impl.IntArrayObserverImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FindAllSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenIntArray_whenFindByAvgEqualSpecification_thenCorrect() throws IntArrayFactoryIllegalArgumentsException, IntArrayException {
    IntArray baseArray = factory.createIntArray(new int[]{2, 2, 2});
    baseArray.addObserver(new IntArrayObserverImpl());
    IntArray avgEqual = factory.createIntArray(new int[]{2, 2, 2});
    avgEqual.addObserver(new IntArrayObserverImpl());
    IntArray avgGreater = factory.createIntArray(new int[]{3, 3, 3});
    avgGreater.addObserver(new IntArrayObserverImpl());
    IntArray avgLess = factory.createIntArray(new int[]{1, 1, 1});
    avgLess.addObserver(new IntArrayObserverImpl());
    FindAllSpecification specification =
            new FindAllSpecification();
    assertTrue(specification.matches(avgEqual));
    assertTrue(specification.matches(avgGreater));
    assertTrue(specification.matches(avgLess));
  }
}
