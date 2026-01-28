package by.glesap.task1.entity;


import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import by.glesap.task1.factory.impl.IntArrayFactoryImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class IntArrayTest {

  private IntArrayFactory intArrayFactory;
  private IntArray intArray;
  private int size;

  @BeforeEach
  void setUp() throws IntArrayFactoryIllegalArgumentsException {
    intArrayFactory = new IntArrayFactoryImpl();
    int[] array = {1, 2, 3, 4, 5};
    size = 5;
    intArray = intArrayFactory.createIntArray(array);
  }

  @AfterEach
  void tearDown() {
    intArrayFactory = null;
    intArray = null;
  }

  @Test
  void givenIndex_whenGetArrayValue_thenReturnIntValue() throws IntArrayException {
    assertEquals(1, intArray.get(0));
  }

  @Test
  void givenIndex_whenSetArrayValue_thenReturnIntValue() throws IntArrayException {
    intArray.set(0, 2);
    assertEquals(2, intArray.get(0));
  }

  @Test
  void givenIndexOutOfBounds_whenGetArrayValue_thenThrowIntArrayException() {
    assertThrows(IntArrayException.class, () -> intArray.get(10));
  }

  @Test
  void givenIndexOutOfBounds_whenSetArrayValue_thenThrowIntArrayException() {
    assertThrows(IntArrayException.class, () -> intArray.set(10, 10));
  }

  @Test
  void whenGetArraySize_thenReturnIntArraySize() {
    assertEquals(intArray.getSize(), size);
  }
}
