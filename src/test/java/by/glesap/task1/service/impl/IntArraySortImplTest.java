package by.glesap.task1.service.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.service.IntArraySort;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertTrue;

class IntArraySortImplTest {

  private IntArrayFactory intArrayFactory;
  private IntArray intArray;
  private IntArray sortedIntArray;
  private IntArraySort intArraySort;


  @BeforeEach
  void setUp() throws IntArrayFactoryIllegalArgumentsException {
    intArrayFactory = new IntArrayFactoryImpl();
    int[] array = {10, -12, 26, 3, 2};
    int[] sortedArray = Arrays.copyOf(array, array.length);
    Arrays.sort(sortedArray);
    sortedIntArray = intArrayFactory.createIntArray(sortedArray);
    intArray = intArrayFactory.createIntArray(array);
    intArraySort = new IntArraySortImpl();
  }

  @AfterEach
  void tearDown() {
    intArray = null;
    sortedIntArray = null;
    intArraySort = null;
    intArrayFactory = null;
  }

  @Test
  void givenUnsortedArray_whenBubbleSort_thenArrayShouldBeSorted() throws IntArrayException {
    intArraySort.bubbleSort(intArray);
    assertTrue(isIntArraySorted(intArray));
  }

  @Test
  void givenUnsortedArray_whenSelectionSort_thenArrayShouldBeSorted() throws IntArrayException {
    intArraySort.selectionSort(intArray);
    assertTrue(isIntArraySorted(intArray));
  }

  @Test
  void givenSortedArray_whenBubbleSort_thenArrayShouldBeSorted() throws IntArrayException {
    intArraySort.bubbleSort(sortedIntArray);
    assertTrue(isIntArraySorted(sortedIntArray));
  }

  @Test
  void givenSortedArray_whenSelectionSort_thenArrayShouldBeSorted() throws IntArrayException {
    intArraySort.selectionSort(sortedIntArray);
    assertTrue(isIntArraySorted(sortedIntArray));
  }

  boolean isIntArraySorted(IntArray intArray) throws IntArrayException {
    for (int i = 0; i < intArray.getSize() - 1; i++) {
      if(intArray.get(i) > intArray.get(i + 1)) {
        return false;
      }
    }
    return true;
  }

}
