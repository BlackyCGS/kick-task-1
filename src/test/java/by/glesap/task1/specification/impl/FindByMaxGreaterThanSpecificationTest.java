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

class FindByMaxGreaterThanSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();
  private final IntArrayOperation operation = new IntArrayOperationImpl();

  @Test
  void givenIntArray_whenFindByMaxGreaterThanSpecification_thenCorrect() throws IntArrayFactoryIllegalArgumentsException, IntArrayException {
    IntArray baseArray = factory.createIntArray(new int[]{1, 2, 3});
    baseArray.addObserver(new IntArrayObserverImpl());
    IntArray maxEqual = factory.createIntArray(new int[]{1, 2, 3});
    maxEqual.addObserver(new IntArrayObserverImpl());
    IntArray maxGreater = factory.createIntArray(new int[]{2, 2, 6});
    maxGreater.addObserver(new IntArrayObserverImpl());
    IntArray maxLess = factory.createIntArray(new int[]{1, 2, 0});
    maxLess.addObserver(new IntArrayObserverImpl());
    FindByMaxGreaterThanSpecification specification =
            new FindByMaxGreaterThanSpecification(operation.findMax(baseArray).get());
    assertFalse(specification.matches(maxEqual));
    assertTrue(specification.matches(maxGreater));
    assertFalse(specification.matches(maxLess));
  }
}
