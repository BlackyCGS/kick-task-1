package by.glesap.task1.factory.impl;

import by.glesap.task1.entity.IntArray;
import by.glesap.task1.exception.IntArrayException;
import by.glesap.task1.exception.IntArrayFactoryIllegalArgumentsException;
import by.glesap.task1.factory.IntArrayFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntArrayFactoryImplTest {

  private IntArrayFactory intArrayFactory;

  @BeforeEach
  void setUp() {
    intArrayFactory = new IntArrayFactoryImpl();
  }

  @Test
  void givenSize_whenCreateIntArray_thenCorrectSize() {
    int size = 10;
    IntArray intArray = intArrayFactory.createEmptyIntArray(size);
    assertEquals(size, intArray.getSize());
  }

  @Test
  void givenArray_whenCreateIntArray_thenCorrectArrayAndSize() throws IntArrayException, IntArrayFactoryIllegalArgumentsException {
    int[] array = {1, 2, 3, 4, 5};
    IntArray intArray = intArrayFactory.createIntArray(array);
    assertEquals(array.length, intArray.getSize());
    for(int i = 0; i < array.length; i++) {
      assertEquals(array[i], intArray.get(i));
    }

  }

  @Test
  void givenArrayAndSize_whenCreateIntArray_thenCorrectArrayAndSize() throws IntArrayException, IntArrayFactoryIllegalArgumentsException {
    int[] array = {1, 2, 3, 4, 5};
    int size = 3;
    IntArray intArray = intArrayFactory.createIntArrayWithSizeLimit(array, size);
    assertEquals(size, intArray.getSize());
    for(int i = 0; i < size; i++) {
      assertEquals(array[i], intArray.get(i));
    }
  }

  @Test
  void givenInvalidArray_whenCreateIntArray_thenThrowsIntArrayFactoryIllegalArgumentsException() {
    assertThrows(IntArrayFactoryIllegalArgumentsException.class,
            () -> intArrayFactory.createIntArray(null));
  }

  @Test
  void givenInvalidArraySize_whenCreateIntArray_thenThrowsIntArrayFactoryIllegalArgumentsException() {
    int[] array = {1, 2, 3, 4, 5};
    assertThrows(IntArrayFactoryIllegalArgumentsException.class,
            () -> intArrayFactory.createIntArrayWithSizeLimit(array, 0), "Size must be " +
                    "greater than 0");
  }
}
