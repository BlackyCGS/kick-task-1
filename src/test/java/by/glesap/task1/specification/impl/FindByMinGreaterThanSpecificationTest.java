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

class FindByMinGreaterThanSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();
  private final IntArrayOperation operation = new IntArrayOperationImpl();

  @Test
  void givenIntArray_whenFindByMinGreaterThanSpecification_thenCorrect() throws IntArrayFactoryIllegalArgumentsException, IntArrayException {
    IntArray baseArray = factory.createIntArray(new int[]{1, 2, 3});
    baseArray.addObserver(new IntArrayObserverImpl());
    IntArray minEqual = factory.createIntArray(new int[]{1, 2, 3});
    minEqual.addObserver(new IntArrayObserverImpl());
    IntArray minGreater = factory.createIntArray(new int[]{2, 2, 3});
    minGreater.addObserver(new IntArrayObserverImpl());
    IntArray minLess = factory.createIntArray(new int[]{1, 2, 0});
    minLess.addObserver(new IntArrayObserverImpl());
    FindByMinGreaterThanSpecification specification =
            new FindByMinGreaterThanSpecification(operation.findMin(baseArray).get());
    assertFalse(specification.matches(minEqual));
    assertTrue(specification.matches(minGreater));
    assertFalse(specification.matches(minLess));
  }
}
