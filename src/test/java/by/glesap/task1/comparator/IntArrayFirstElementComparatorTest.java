package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayFirstElementComparatorTest {

  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenArrays_whenCompare_thenCorrect() throws IntArrayFactoryIllegalArgumentsException {
    IntArray baseArray = factory.createIntArray(new int[]{1});
    IntArray arrayEquals = factory.createIntArray(new int[]{1});
    IntArray arrayLess = factory.createIntArray(new int[]{0});
    IntArray arrayGreater = factory.createIntArray(new int[]{2});

    IntArrayFirstElementComparator comparator = new IntArrayFirstElementComparator();
    assertEquals(0, comparator.compare(baseArray, arrayEquals));
    assertEquals(1, comparator.compare(baseArray, arrayLess));
    assertEquals(-1, comparator.compare(baseArray, arrayGreater));
  }
}
