package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArraySizeComparatorTest {

  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenArrays_whenCompare_thenCorrect() {
    IntArray baseArray = factory.createEmptyIntArray(2);
    IntArray arrayEquals = factory.createEmptyIntArray(2);
    IntArray arrayLess = factory.createEmptyIntArray(1);
    IntArray arrayGreater = factory.createEmptyIntArray(3);

    IntArraySizeComparator comparator = new IntArraySizeComparator();
    assertEquals(0, comparator.compare(baseArray, arrayEquals));
    assertEquals(1, comparator.compare(baseArray, arrayLess));
    assertEquals(-1, comparator.compare(baseArray, arrayGreater));
  }
}
