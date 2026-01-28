package by.glesap.task1.comparator;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayIdComparatorTest {

  private final IntArrayFactory factory = new IntArrayFactoryImpl();

  @Test
  void givenArrays_whenCompare_thenCorrect() {
    IntArray baseArray = factory.createEmptyIntArray(1);
    List<IntArray> arrays = new ArrayList<>();
    for (int i = 0; i < 10; i++) {
      arrays.add(factory.createEmptyIntArray(1));
      int compareResult = baseArray.getUuid().compareTo(arrays.get(i).getUuid());
      IntArrayIdComparator comparator = new IntArrayIdComparator();
      assertEquals(compareResult, comparator.compare(baseArray, arrays.get(i)));
    }
  }
}
