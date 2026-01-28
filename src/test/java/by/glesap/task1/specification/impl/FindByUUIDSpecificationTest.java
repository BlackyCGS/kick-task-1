package by.glesap.task1.specification.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FindByUUIDSpecificationTest {
  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @RepeatedTest(100)
  void givenIntArray_whenFindByUUIDSpecification_thenCorrect() {
    IntArray baseArray = factory.createEmptyIntArray(1);
    FindByUUIDSpecification specification = new FindByUUIDSpecification(baseArray.getUuid());
    assertTrue(specification.matches(baseArray));
    IntArray notEqualArray = factory.createEmptyIntArray(2);
    assertFalse(specification.matches(notEqualArray));
  }
}
