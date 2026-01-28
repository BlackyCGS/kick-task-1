package by.glesap.task1.service.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import by.glesap.task1.service.IntArrayOperation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayOperationImplTest {

  private IntArrayFactory intArrayFactory;
  private IntArray intArray;
  private IntArrayOperation intArrayOperation;
  private Double sum;

  @BeforeEach
  void setUp() throws IntArrayFactoryIllegalArgumentsException {
    intArrayFactory = new IntArrayFactoryImpl();
    sum = 0D;
    int[] array = {10, -12, 26, 3, 2};
    for (int j : array) {
      sum += j;
    }
    intArray = intArrayFactory.createIntArray(array);
    intArrayOperation = new IntArrayOperationImpl();
  }

  @AfterEach
  void tearDown() {
    intArray = null;
    intArrayFactory = null;
    intArrayOperation = null;
  }

  @Test
  void givenIntArray_whenFindMin_thenReturnMin() throws IntArrayException {
    assertEquals(-12, intArrayOperation.findMin(intArray).get());
  }

  @Test
  void givenIntArray_whenFindMax_thenReturnMax() throws IntArrayException {
    assertEquals(26, intArrayOperation.findMax(intArray).get());
  }

  @Test
  void givenIntArray_whenFindSum_thenReturnSum() throws IntArrayException {
    assertEquals(sum, intArrayOperation.findSum(intArray).get());
  }
}
